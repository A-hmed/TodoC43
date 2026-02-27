package com.route.todoc43.main.fragments.list_fragment

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import com.kizitonwose.calendar.core.Week
import com.kizitonwose.calendar.core.WeekDay
import com.kizitonwose.calendar.core.atStartOfMonth
import com.kizitonwose.calendar.core.firstDayOfWeekFromLocale
import com.kizitonwose.calendar.view.WeekDayBinder
import com.kizitonwose.calendar.view.WeekHeaderFooterBinder
import com.route.todoc43.R
import com.route.todoc43.database.MyDatabase
import com.route.todoc43.databinding.FragmentListBinding
import com.route.todoc43.main.fragments.list_fragment.adapter.TasksAdapter
import com.route.todoc43.utils.DayViewHolder
import com.route.todoc43.utils.WeekHeaderViewHolder
import java.time.LocalDate
import java.time.YearMonth
import java.time.ZoneId
import java.time.format.TextStyle
import java.util.Locale


///Java - kotlin -> Calendar - LocalData

///From imported package CalendarDay

class ListFragment : Fragment() {
    lateinit var binding: FragmentListBinding
    val adapter = TasksAdapter(emptyList())
    var selectedDate = LocalDate.now()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        refreshTasks()
        initCalendar()
        binding.tasksRecyclerView.adapter = adapter
    }

    private fun initCalendar() {
        binding.calendarView.dayBinder = object : WeekDayBinder<DayViewHolder> {
            // Called only when a new container is needed.
            override fun create(view: View) = DayViewHolder(view)

            // Called every time we need to reuse a container.
            override fun bind(container: DayViewHolder, weekDay: WeekDay) {
                container.dayNumberTextView.text = weekDay.date.dayOfMonth.toString()
                container.dayNameTextView.text =
                    weekDay.date.dayOfWeek.getDisplayName(TextStyle.SHORT, Locale.getDefault())
                container.view.setOnClickListener {
                    selectedDate = weekDay.date
                    binding.calendarView.notifyCalendarChanged()
                    refreshTasks()
                }

                if (selectedDate == weekDay.date) {
                    container.dayNameTextView.setTextColor(
                        ContextCompat.getColor(
                            activity,
                            R.color.blue
                        )
                    )
                    container.dayNumberTextView.setTextColor(
                        ContextCompat.getColor(
                            activity,
                            R.color.blue
                        )
                    )
                } else {
                    container.dayNameTextView.setTextColor(
                        ContextCompat.getColor(
                            activity,
                            R.color.light_black
                        )
                    )
                    container.dayNumberTextView.setTextColor(
                        ContextCompat.getColor(
                            activity,
                            R.color.light_black
                        )
                    )
                }

            }
        }
        binding.calendarView.weekHeaderBinder =
            object : WeekHeaderFooterBinder<WeekHeaderViewHolder> {
                override fun create(view: View): WeekHeaderViewHolder = WeekHeaderViewHolder(view)

                override fun bind(
                    container: WeekHeaderViewHolder,
                    data: Week
                ) {
                    var monthName = data.days[0].date.month.getDisplayName(
                        TextStyle.FULL,
                        Locale.getDefault()
                    )
                    var year = data.days[0].date.year
                    container.monthName.setText(
                        "$year / $monthName"
                    )
                }

            }

        val currentDate = LocalDate.now()
        val currentMonth = YearMonth.now()
        val startDate = currentMonth.minusMonths(100).atStartOfMonth() // Adjust as needed
        val endDate = currentMonth.plusMonths(100).atEndOfMonth() // Adjust as needed
        val firstDayOfWeek = firstDayOfWeekFromLocale() // Available from the library
        binding.calendarView.setup(startDate, endDate, firstDayOfWeek) ///xxxxx
        binding.calendarView.scrollToWeek(currentDate)
    }

    fun refreshTasks() {
        val millis = selectedDate.atTime(12, 0)
            .atZone(ZoneId.systemDefault())
            .toInstant()
            .toEpochMilli()

        val tasks = MyDatabase.getDataBase().getTodoDao().getTasksByDate(millis)
        Log.e("AddTask-ListFragment", "selectedDate.toEpochDay() = ${millis}")
        adapter.tasks = tasks
        adapter.notifyDataSetChanged()
        binding.emptyViewText.isVisible = tasks.isEmpty()


    }

}