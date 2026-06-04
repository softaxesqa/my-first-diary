package com.example.myfirstdiary.utils
import android.os.Build
import androidx.annotation.RequiresApi
import java.text.SimpleDateFormat
import java.time.YearMonth
import java.util.Calendar
import java.util.Date
import java.util.Locale

object DateUtils {

    // 1. Calendar Grid ke liye dates generate karna
    fun getDatesInMonth(year: Int, month: Int): List<Int?> {
        val yearMonth = YearMonth.of(year, month)
        val firstDayOfMonth = yearMonth.atDay(1).dayOfWeek.value // 1 (Mon) to 7 (Sun)
        val daysInMonth = yearMonth.lengthOfMonth()
        val dates = mutableListOf<Int?>()

        // Sunday (7) se grid start karne ka offset
        val offset = if (firstDayOfMonth == 7) 0 else firstDayOfMonth
        repeat(offset) { dates.add(null) }
        for (i in 1..daysInMonth) {
            dates.add(i)
        }
        return dates
    }


    // DateUtils ke andar ye function add karein ya update karein
    fun getFormattedTime(hour: Int, minute: Int): String {
        val calendar = Calendar.getInstance()
        calendar.set(Calendar.HOUR_OF_DAY, hour)
        calendar.set(Calendar.MINUTE, minute)

        // "hh:mm a" -> Yehi wo magic hai jo AM/PM laye ga
        val sdf = SimpleDateFormat("hh:mm a", Locale.getDefault())
        return sdf.format(calendar.time)
    }

    // 2. Simple Date Format (12 Mar, 2026)
    fun formatMillisToDate(timestamp: Long): String {
        val sdf = SimpleDateFormat("dd MMM, yyyy", Locale.getDefault())
        return sdf.format(Date(timestamp))
    }

    // 3. Reminder Display Format (12 Mar, 10:30 AM)
    fun formatReminderDisplay(millis: Long): String {
        val formatter = SimpleDateFormat("dd MMM, hh:mm a", Locale.getDefault())
        return formatter.format(Date(millis))
    }

    // 4. Din ka bilkul start (00:00:00) - Filter ke liye
    fun getStartOfDay(timestamp: Long): Long {
        val calendar = Calendar.getInstance().apply {
            timeInMillis = timestamp
            set(Calendar.HOUR_OF_DAY, 0)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }
        return calendar.timeInMillis
    }

    // 5. Din ka bilkul end (23:59:59) - Filter ke liye
    fun getEndOfDay(timestamp: Long): Long {
        val calendar = Calendar.getInstance().apply {
            timeInMillis = timestamp
            set(Calendar.HOUR_OF_DAY, 23)
            set(Calendar.MINUTE, 59)
            set(Calendar.SECOND, 59)
            set(Calendar.MILLISECOND, 999)
        }
        return calendar.timeInMillis
    }


    // 1. Sirf Date update karne ke liye (Time purana hi rahega)
    fun updateDateInTimestamp(currentTimestamp: Long?, newDateMillis: Long): Long {
        val calendar = Calendar.getInstance()
        // Agar pehle se koi time set hai to wo rakho, warna current system time
        calendar.timeInMillis = currentTimestamp ?: System.currentTimeMillis()

        val newDateCal = Calendar.getInstance().apply { timeInMillis = newDateMillis }

        calendar.set(Calendar.YEAR, newDateCal.get(Calendar.YEAR))
        calendar.set(Calendar.MONTH, newDateCal.get(Calendar.MONTH))
        calendar.set(Calendar.DAY_OF_MONTH, newDateCal.get(Calendar.DAY_OF_MONTH))

        return calendar.timeInMillis
    }

    // 2. Sirf Time update karne ke liye (Date purani hi rahegi)
    fun updateTimeInTimestamp(currentTimestamp: Long?, hour: Int, minute: Int): Long {
        val calendar = Calendar.getInstance()
        // Agar date pehle se set hai to wo use karo, warna aaj ki date
        calendar.timeInMillis = currentTimestamp ?: System.currentTimeMillis()

        calendar.set(Calendar.HOUR_OF_DAY, hour)
        calendar.set(Calendar.MINUTE, minute)
        calendar.set(Calendar.SECOND, 0)
        calendar.set(Calendar.MILLISECOND, 0)

        return calendar.timeInMillis
    }


    fun getFormattedTimeFromTimestamp(timestamp: Long): String {
        val sdf = SimpleDateFormat("hh:mm a", Locale.getDefault())
        return sdf.format(Date(timestamp))
    }

    fun getNextRepeatTime(repeat: RepeatMode, originalTime: Long): Long {
        val calendar = Calendar.getInstance().apply {
            timeInMillis = originalTime
        }

        // Ab ye "Daily" (String) ke bajaye RepeatMode.DAILY (Enum) check karega
        when (repeat) {
            RepeatMode.DAILY -> calendar.add(Calendar.DAY_OF_YEAR, 1)
            RepeatMode.WEEKLY -> calendar.add(Calendar.WEEK_OF_YEAR, 1)
            RepeatMode.MONTHLY -> calendar.add(Calendar.MONTH, 1)
            RepeatMode.YEARLY -> calendar.add(Calendar.YEAR, 1)
            RepeatMode.ONCE -> { /* Kuch nahi karna */
            }
        }

        return calendar.timeInMillis
    }
}




