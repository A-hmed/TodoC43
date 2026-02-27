package com.route.todoc43.utils

import android.view.View
import com.kizitonwose.calendar.view.ViewContainer
import com.route.todoc43.databinding.CalendarWeekHeaderBinding

class WeekHeaderViewHolder(view: View) : ViewContainer(view) {
    val monthName = CalendarWeekHeaderBinding.bind(view).monthName

}