package com.example.jeefocuswidget
import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.widget.RemoteViews
import java.time.Duration
import java.time.LocalDate
import java.time.ZoneId
import java.time.format.DateTimeFormatter
class JeeWidgetProvider : AppWidgetProvider() {
 override fun onUpdate(context: Context, manager: AppWidgetManager, ids: IntArray) { ids.forEach { update(context,manager,it) } }
 companion object {
  private val goals=listOf("PHYSICS","CHEMISTRY","MATHEMATICS")
  private val quotes=listOf("The secret of getting ahead is getting started. — Mark Twain","It always seems impossible until it's done. — Nelson Mandela","Great things are done by a series of small things. — Van Gogh","Well done is better than well said. — Benjamin Franklin","Doubt kills more dreams than failure ever will. — Suzy Kassem")
  fun updateAll(context: Context, manager: AppWidgetManager) { manager.getAppWidgetIds(ComponentName(context,JeeWidgetProvider::class.java)).forEach { update(context,manager,it) } }
  private fun update(context: Context, manager: AppWidgetManager, id: Int) {
   val v=RemoteViews(context.packageName,R.layout.widget_jee); val zone=ZoneId.of("Asia/Kolkata"); val now=java.time.ZonedDateTime.now(zone)
   val target=LocalDate.of(2027,1,21); val days=Duration.between(now.toLocalDate().atStartOfDay(zone),target.atStartOfDay(zone)).toDays()
   v.setTextViewText(R.id.clock,now.format(DateTimeFormatter.ofPattern("HH:mm")))
   v.setTextViewText(R.id.countdown,"${days.coerceAtLeast(0)} DAYS"); v.setTextViewText(R.id.target,"TARGET • 21 JAN 2027")
   v.setTextViewText(R.id.quote,"“${quotes[now.dayOfYear % quotes.size]}”")
   val p=context.getSharedPreferences("jee_widget",Context.MODE_PRIVATE); val goal=p.getInt("goal",0)%goals.size
   v.setTextViewText(R.id.goal,"TODAY: ${goals[goal]} • TAP TO CHANGE")
   val i=Intent(context,WidgetActionReceiver::class.java); val pi=PendingIntent.getBroadcast(context,id,i,PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE)
   v.setOnClickPendingIntent(R.id.goal,pi); manager.updateAppWidget(id,v)
  }
 }
}