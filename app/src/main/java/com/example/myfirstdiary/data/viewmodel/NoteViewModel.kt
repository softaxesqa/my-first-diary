package com.example.myfirstdiary.data.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myfirstdiary.data.model.Category
import com.example.myfirstdiary.data.model.NoteData
import com.example.myfirstdiary.data.receiver.handleSetReminder
import com.example.myfirstdiary.data.repository.NoteRepository
import com.example.myfirstdiary.utils.DateUtils
import com.example.myfirstdiary.utils.NoteState
import com.example.myfirstdiary.utils.RepeatMode
import com.example.myfirstdiary.utils.categories

import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.YearMonth
import java.time.ZoneId
import javax.inject.Inject
@HiltViewModel
class NoteViewModel @Inject constructor(
    private val repository: NoteRepository
) : ViewModel() {


    // --- 1. UI State (Internal Private) ---
    private val _noteTitle = MutableStateFlow("")
    private val _noteBody = MutableStateFlow("")
    private val _searchQuery = MutableStateFlow("")
    private val _selectedCategoryId = MutableStateFlow(0)
    private val _editingReminderTime = MutableStateFlow<Long?>(null)
    private var currentEditingId: Int? = null

    private val _reminderDate = MutableStateFlow<Any>(com.example.myfirstdiary.R.string.select_date)
    val reminderDate: StateFlow<Any> = _reminderDate.asStateFlow()

    private val _reminderTime = MutableStateFlow<Any>(com.example.myfirstdiary.R.string.select_time)
    val reminderTime: StateFlow<Any> = _reminderTime.asStateFlow()

    private val _reminderRepeat = MutableStateFlow<RepeatMode>(RepeatMode.ONCE)
    val reminderRepeat= _reminderRepeat.asStateFlow()

    val noteTitle = _noteTitle.asStateFlow()
    val noteBody = _noteBody.asStateFlow()
    val selectedCategoryId = _selectedCategoryId.asStateFlow()
    private val _currentTabId = MutableStateFlow(0)
    val currentTabId: StateFlow<Int> = _currentTabId.asStateFlow()
    val searchQuery = _searchQuery.asStateFlow()
    fun onTabSelected(id: Int) {
        _currentTabId.value = id
    }
    init {
        onTabSelected(0)
    }
    private val _currentYearMonth = MutableStateFlow(YearMonth.now())
    val currentYearMonth = _currentYearMonth.asStateFlow()

    val monthTitle: StateFlow<String> = _currentYearMonth.map {
        it.month.name.lowercase().replaceFirstChar { char -> char.uppercase() } + " ${it.year}"
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000), // Battery bachata hai
        initialValue = "" // Shuruati value
    )

    private val _selectedDate = MutableStateFlow(LocalDate.now())
    val selectedDate = _selectedDate.asStateFlow()

    val calendarDates = _currentYearMonth.map { ym ->
        DateUtils.getDatesInMonth(ym.year, ym.monthValue)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    @OptIn(ExperimentalCoroutinesApi::class)
    val filteredNotes: StateFlow<NoteState> = _currentTabId
        .flatMapLatest { tabId ->
            if (tabId == 0) {
                repository.getAllNotes
            } else {
                repository.getNotesByCategory(tabId)
            }
        }
        .map { list ->
            if (list.isEmpty()) {
                NoteState.Empty
            } else {
                NoteState.Success(list)
            }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = NoteState.Loading
        )



    // C. Trash Notes
    val allTrashNotes: StateFlow<NoteState> = repository.getTrashNotes
        .map {
            if (it.isEmpty()) {
                NoteState.Empty
            } else {
                NoteState.Success(it)
            }
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), NoteState.Loading)

    // --- 4. Logic Functions ---

    fun onTitleChanged(newTitle: String) { _noteTitle.value = newTitle }
    fun onBodyChanged(newBody: String) { _noteBody.value = newBody }
    fun onCategorySelected(categoryId: Int) { _selectedCategoryId.value = categoryId }

    fun loadNoteForEditing(noteId: Int) {
        viewModelScope.launch(Dispatchers.IO) {
            val note = repository.getNotesById(noteId)
            note?.let {
                currentEditingId = note.id
                _noteTitle.value = note.heading
                _noteBody.value = note.body
                _selectedCategoryId.value = note.categoryId
                _reminderRepeat.value = it.reminderRepeat
                _editingReminderTime.value = note.reminderTime
                _editingReminderTime.value?.let { timestamp ->
                    _reminderDate.value = DateUtils.formatMillisToDate(timestamp)
                    _reminderTime.value = DateUtils.getFormattedTimeFromTimestamp(timestamp)
                }
            }
        }
    }
    fun resetFields() {
        currentEditingId = null
        _noteTitle.value = ""
        _noteBody.value = ""
        _selectedCategoryId.value = 1
        _editingReminderTime.value = null
        _reminderDate.value = com.example.myfirstdiary.R.string.select_date
        _reminderTime.value = com.example.myfirstdiary.R.string.select_time
        _reminderRepeat.value = RepeatMode.ONCE

    }
            fun saveNote() {
                viewModelScope.launch {
                    val noteToSave = NoteData(
                        id = if (currentEditingId != -1) currentEditingId else 0,
                        heading = _noteTitle.value,
                        body = _noteBody.value,
                        categoryId = _selectedCategoryId.value,
                        reminderTime = _editingReminderTime.value,
                        reminderRepeat = _reminderRepeat.value,
                        isPinned = false,
                    )
                    val resultId: Long = repository.insertNote(noteToSave)
                    currentEditingId = resultId.toInt()
                }
            }
    fun togglePin(noteId: Int) {
        viewModelScope.launch {
            val noteToPin = repository.getNotesById(noteId)
            noteToPin?.let {
                repository.insertNote(it.copy(isPinned = !it.isPinned))
            }
        }
    }

    fun moveToTrash(noteId: Int) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.moveToTrashNotes(noteId)
        }
    }

    fun restoreFromTrash(noteId: Int) {
        viewModelScope.launch {
            repository.restoreFromTrash(noteId)
        }
    }

    fun deletePermanently(id: Int) {
        viewModelScope.launch {
            repository.deletePermanently(id)
        }
    }



    fun updateDate(label: String, millis: Long, onInvalidDate: () -> Unit) {
        // 1. Validation Check: Kya selected date aaj ya future ki hai?
        val selectedDayStart = DateUtils.getStartOfDay(millis)
        val todayStart = DateUtils.getStartOfDay(System.currentTimeMillis())

        if (selectedDayStart >= todayStart) {
            // AGAR SAHI HAI: Update karo
            _reminderDate.value = label

            _editingReminderTime.value = DateUtils.updateDateInTimestamp(
                currentTimestamp = _editingReminderTime.value,
                newDateMillis = millis
            )
        } else {
            // AGAR PURANI HAI: UI ko batao
            onInvalidDate()
        }
    }

    fun updateTime(hour: Int, minute: Int, onInvalidTime: () -> Unit) {
        // 1. UI ke liye formatted string (Ab is mein AM/PM pakka aayega)


      val newTimeStamp =   DateUtils.updateTimeInTimestamp(
            currentTimestamp = _editingReminderTime.value,
            hour = hour,
            minute = minute
      )
      if((newTimeStamp > System.currentTimeMillis())){
          _reminderTime.value = DateUtils.getFormattedTime(hour, minute)
          _editingReminderTime.value = newTimeStamp
      }
      else {
          // AGAR GALAT HAI: Kuch update mat karo, sirf UI ko batao
          onInvalidTime()
      }


    }

    fun updateRepeat(repeat: RepeatMode) {
        _reminderRepeat.value = repeat
    }


    fun scheduleAlarm(context: Context) {
        val time = _editingReminderTime.value
        val title = _noteTitle.value
        val desc = _noteBody.value
        val selectedTime = _editingReminderTime.value ?: return
        val currentTime = System.currentTimeMillis()
        if (selectedTime <= currentTime) {
            return
        }
        if (time != null) {
            handleSetReminder(
                context = context,
                triggerTime = time,
                noteTitle = title,
                noteDescription = desc,
                repeat = _reminderRepeat.value,
                noteId = currentEditingId ?: 0
            )
        }
    }
    val visibleCategoryCounts: StateFlow<List<Pair<Category, Int>>> = repository.getAllReminderCounts()
        .map { counts ->
            counts.mapNotNull { entry ->
                val category = categories.find { it.id == entry.categoryId }
                if (category != null && entry.count > 0) {
                    category to entry.count
                } else null
            }
        }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())



    @OptIn(ExperimentalCoroutinesApi::class)
    val remindersNotes : StateFlow<NoteState> = selectedCategoryId.filterNotNull().flatMapLatest { categoryId ->
        repository.getReminderNotes(categoryId)
    }   .map { list ->
        if (list.isEmpty()) {
            NoteState.Empty
        } else {
            NoteState.Success(list)
        }
    }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), NoteState.Loading)

    private val _selectedTimestamp = MutableStateFlow(System.currentTimeMillis())

    @OptIn(ExperimentalCoroutinesApi::class)
    val notesByDate: StateFlow<NoteState> = _selectedTimestamp
        .flatMapLatest { ts ->
            repository.getNotesByDate(DateUtils.getStartOfDay(ts), DateUtils.getEndOfDay(ts))
        }
        .map {
            if (it.isEmpty()) {
                NoteState.Empty
            } else {
                NoteState.Success(it)
            }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = NoteState.Loading
        )

    fun updateSelectedDate(date: Int) {
        val newDate = _currentYearMonth.value.atDay(date)
        _selectedDate.value = newDate

        val ts = newDate.atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli()
        _selectedTimestamp.value = ts
    }
    fun updateYearMonth(selectedYear: Int, selectedMonth: Int) {
        val newYearMonth = YearMonth.of(selectedYear, selectedMonth)
        _currentYearMonth.value = newYearMonth
        val currentDay = _selectedDate.value.dayOfMonth
        val safeDay = currentDay.coerceAtMost(newYearMonth.lengthOfMonth())
        updateSelectedDate(safeDay)
    }

    fun moveToNextMonth() {
        val newMonth = _currentYearMonth.value.plusMonths(1)
        _currentYearMonth.value = newMonth
        val currentDay = _selectedDate.value.dayOfMonth
        val safeDay = currentDay.coerceAtMost(newMonth.lengthOfMonth())
        updateSelectedDate(safeDay)

    }

    fun moveToPreviousMonth() {
        val newMonth = _currentYearMonth.value.minusMonths(1)
        _currentYearMonth.value = newMonth
        val currentDay = _selectedDate.value.dayOfMonth
        val safeDay = currentDay.coerceAtMost(newMonth.lengthOfMonth())
        updateSelectedDate(safeDay)
    }

    fun resetToday() {
        val today = LocalDate.now()
        val currentMonth = YearMonth.now()

        _currentYearMonth.value = currentMonth

        _selectedDate.value = today

        val ts = today.atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli()
        _selectedTimestamp.value = ts

    }


    @OptIn(ExperimentalCoroutinesApi::class)
    val searchedNotes = _searchQuery
        .flatMapLatest { query ->
            if (query.isEmpty()) {
               repository.getAllNotes
            } else {
                // Agar user ne kuch likha hai, toh filtered notes dikhao
                repository.searchNotes(query)
            }
        }.map { list ->
            if (list.isEmpty()) {
               NoteState.Empty
            } else {
               NoteState.Success(list)
            }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = NoteState.Loading
        )
    fun onSearchQueryChanged(query: String) {
        _searchQuery.value = query.trim()
    }
}


