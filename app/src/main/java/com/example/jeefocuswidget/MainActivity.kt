package com.example.jeefocuswidget
import android.app.Activity
import android.appwidget.AppWidgetManager
import android.os.Bundle
class MainActivity : Activity() { override fun onCreate(savedInstanceState: Bundle?) { super.onCreate(savedInstanceState); JeeWidgetProvider.updateAll(this, AppWidgetManager.getInstance(this)); finish() } }