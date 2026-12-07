package com.example.schedule

import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.Context
import android.content.Intent
import android.widget.RemoteViews
import java.util.Calendar

class ScheduleWidget : AppWidgetProvider() {

    override fun onUpdate(context: Context, manager: AppWidgetManager, ids: IntArray) {
        val (dayTitle, lessonsRaw) = getTodaySchedule()
        for (id in ids) {
            val views = RemoteViews(context.packageName, R.layout.widget)
            views.setTextViewText(R.id.tv_widget_day, dayTitle)

            // Передаем текст уроков через RemoteViews Service или формируем текстовый блок,
            // но чтобы гарантированно заработало без лишних сервисов на телефоне:
            // Сформируем красивый читаемый список прямо в RemoteViews через обертку или заменой строк.
            views.setTextViewText(R.id.lv_schedule_items, formatLessons(lessonsRaw))
            
            manager.updateAppWidget(id, views)
        }
    }

    private fun formatLessons(raw: String): CharSequence {
        // Если хочешь классический TextView с идеальными отступами и переносами:
        return raw.replace(Regex("(\\d+)\\s*\\((.*?)\\)"), "$1  •  Каб. $2")
    }

    private fun getTodaySchedule(): Pair<String, String> {
        return when (Calendar.getInstance().get(Calendar.DAY_OF_WEEK)) {
            Calendar.MONDAY -> "Понедельник" to MON
            Calendar.TUESDAY -> "Вторник" to TUE
            Calendar.WEDNESDAY -> "Среда" to WED
            Calendar.THURSDAY -> "Четверг" to THU
            Calendar.FRIDAY -> "Пятница" to FRI
            Calendar.SATURDAY -> "Суббота" to "Уроков нет 🎉"
            else -> "Воскресенье" to "Уроков нет 🎉"
        }
    }

    companion object {
        const val MON = """08:00–08:30  Разговоры о важном
08:35–09:15  ОБЗР (214)
09:30–10:10  Алгебра
10:25–11:05  Алгебра
11:20–12:00  Алгебра
12:10–12:50  История
13:00–13:40  География (407)
14:00–14:30  Физкультура (103)"""

        const val TUE = """08:00–08:40  Информатика (404)
08:50–09:30  Информатика (406)
09:50–10:30  Русский язык
10:50–11:30  Русский язык
11:50–12:30  Черчение (212)
12:35–13:15  Геометрия
13:20–14:00  Геометрия"""

        const val WED = """08:00–08:40  Информатика (404)
08:50–09:30  Информатика (406)
09:50–10:30  Англ. яз. (200)
10:50–11:30  Англ. яз. (307)
11:50–12:30  Литература
12:35–13:15  Обществознание
13:20–14:00  Финансовая грамотность"""

        const val THU = """08:00–08:30  Россия мои горизонты
08:35–09:15  Геометрия
09:30–10:10  Вероятность и статистика
10:25–11:05  Англ. яз. (200)
11:20–12:00  Литература
12:10–12:50  Химия (213)
13:00–13:40  Литература
14:00–14:30  Физкультура (103)"""

        const val FRI = """08:00–08:40  Физика (211)
08:50–09:30  Физика (211)
09:50–10:30  Алгебра
10:50–11:30  Алгебра
11:50–12:30  Функциональная грамотность
12:35–13:15  Обществознание
13:20–14:00  Биология"""
    }
}
