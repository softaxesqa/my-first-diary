package com.example.myfirstdiary.data.receiver

import android.app.NotificationManager
import android.app.PendingIntent
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.util.Log
import androidx.core.app.NotificationCompat
import com.example.myfirstdiary.MainActivity
import com.example.myfirstdiary.R
import com.example.myfirstdiary.data.local.NoteDao
import com.example.myfirstdiary.utils.DateUtils.getNextRepeatTime
import com.example.myfirstdiary.utils.RepeatMode
import com.example.myfirstdiary.utils.setReminder
import dagger.hilt.EntryPoint
import dagger.hilt.InstallIn
import dagger.hilt.android.EntryPointAccessors
import dagger.hilt.components.SingletonComponent
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@EntryPoint
@InstallIn(SingletonComponent::class)
interface ReceiverEntryPoint {
    fun noteDao(): NoteDao
}
class ReminderReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context?, intent: Intent?) {
        val ctx = context ?: return
        val heading  =  intent?.getStringExtra("heading") ?: "Diary Reminder"
        val body  =  intent?.getStringExtra("body") ?: ""
        val noteId  =  intent?.getIntExtra("noteId", -1) ?: -1
        val repeatString = intent?.getStringExtra("repeat")
        val repeat = try {
            if (repeatString != null) RepeatMode.valueOf(repeatString) else RepeatMode.ONCE
        } catch (e: Exception) {
            RepeatMode.ONCE
        }
        val originalTime = intent?.getLongExtra("triggerTime", System.currentTimeMillis()) ?: System.currentTimeMillis()

        val entryPoint = EntryPointAccessors.fromApplication(ctx, ReceiverEntryPoint::class.java)
        val dao = entryPoint.noteDao()
        CoroutineScope(Dispatchers.IO).launch {
            val note = dao.getNoteById(noteId)

            if (note != null && note.isDeleted) {
                if (repeat != RepeatMode.ONCE) {

                    val nextTime = getNextRepeatTime(repeat, originalTime)
                    if (nextTime > System.currentTimeMillis()) {
                        setReminder(ctx, nextTime, heading, body, repeat, noteId)
                    }
                }
                return@launch
            }
        if (repeat == RepeatMode.ONCE && noteId != -1) {
                dao.clearReminderAfterFire(noteId)
            }
         else {
            val nextTime = getNextRepeatTime(repeat, originalTime)
            if (nextTime > System.currentTimeMillis()) {
                setReminder(ctx, nextTime, heading, body, repeat, noteId)
            }
         }
        val activityIntent = Intent(context, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            putExtra("noteId", noteId)
        }

        val pendingIntent = PendingIntent.getActivity(
            context, noteId, activityIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val notification = NotificationCompat.Builder(ctx, "diary_reminders")
            .setSmallIcon(R.drawable.alarm)
            .setContentTitle(heading)
            .setContentText(body)
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setAutoCancel(true)
            .setContentIntent(pendingIntent)
            .build()


        val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        manager.notify(noteId, notification)

    }
}}




fun abc(){
    Log.d("msg","Ma ny yeah change kia ")
}









