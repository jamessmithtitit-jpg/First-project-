package com.example.jeefocuswidget
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.appwidget.AppWidgetManager
class WidgetActionReceiver : BroadcastReceiver() { override fun onReceive(context: Context, intent: Intent) { val p=context.getSharedPreferences("jee_widget", Context.MODE_PRIVATE); p.edit().putInt("goal",(p.getInt("goal",0)+1)%3).apply(); JeeWidgetProvider.updateAll(context, AppWidgetManager.getInstance(context)) } }