package com.example.myfirstdiary.utils

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import android.provider.Settings
import com.example.myfirstdiary.data.receiver.ReminderReceiver

fun setReminder( context: Context,
                 triggerTime: Long,
                 title: String,
                 body: String,
                 repeat: RepeatMode,
                 noteId: Int){
    val alarmManager  = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
    val intent = Intent(context, ReminderReceiver::class.java).apply {
        action = "com.example.myfirstdiary.ACTION_REMINDER"
        putExtra("heading", title)
        putExtra("body", body)
        putExtra("repeat", repeat.name)
        putExtra("noteId", noteId)
    }

    val pendingIntent = PendingIntent.getBroadcast(
        context,
        noteId,
        intent,
        PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
    )

    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {

        if (alarmManager.canScheduleExactAlarms()) {
            alarmManager.setExactAndAllowWhileIdle(
                AlarmManager.RTC_WAKEUP,
                triggerTime,
                pendingIntent
            )

        }
        else {

            val intentPermission = Intent(Settings.ACTION_REQUEST_SCHEDULE_EXACT_ALARM)
            intentPermission.flags = Intent.FLAG_ACTIVITY_NEW_TASK
            context.startActivity(intentPermission)

        }

    } else {
        alarmManager.setExactAndAllowWhileIdle(
            AlarmManager.RTC_WAKEUP,
            triggerTime,
            pendingIntent
        )
    }
}
