package com.route.todoc43.utils

import android.view.View
import com.kizitonwose.calendar.view.ViewContainer
import com.route.todoc43.databinding.CalendarDayLayoutBinding

class DayViewContainer(view: View) : ViewContainer(view) {
    val textView = CalendarDayLayoutBinding.bind(view).calendarDayText
}