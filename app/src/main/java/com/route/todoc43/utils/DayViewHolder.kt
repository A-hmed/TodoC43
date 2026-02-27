package com.route.todoc43.utils

import android.view.View
import com.kizitonwose.calendar.view.ViewContainer
import com.route.todoc43.databinding.CalendarDayLayoutBinding

class DayViewHolder(view: View) : ViewContainer(view) {
    val dayNumberTextView = CalendarDayLayoutBinding.bind(view).calendarDayText
    val dayNameTextView = CalendarDayLayoutBinding.bind(view).dayNameText

}