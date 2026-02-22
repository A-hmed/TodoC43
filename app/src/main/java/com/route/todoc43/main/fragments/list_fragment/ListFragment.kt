package com.route.todoc43.main.fragments.list_fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.kizitonwose.calendar.core.WeekDay
import com.kizitonwose.calendar.core.atStartOfMonth
import com.kizitonwose.calendar.core.firstDayOfWeekFromLocale
import com.kizitonwose.calendar.view.WeekDayBinder
import com.route.todoc43.database.MyDatabase
import com.route.todoc43.databinding.FragmentListBinding
import com.route.todoc43.main.fragments.list_fragment.adapter.TasksAdapter
import com.route.todoc43.utils.DayViewContainer
import java.time.LocalDate
import java.time.YearMonth


///Java - kotlin -> Calendar - LocalData

///From imported package CalendarDay

class ListFragment : Fragment() {
    lateinit var binding: FragmentListBinding
    val adapter = TasksAdapter(emptyList())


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
        binding.calendarView.dayBinder = object : WeekDayBinder<DayViewContainer> {
            // Called only when a new container is needed.
            override fun create(view: View) = DayViewContainer(view)

            // Called every time we need to reuse a container.
            override fun bind(container: DayViewContainer, data: WeekDay) {
                container.textView.text = data.date.dayOfMonth.toString()
            }
        }
        val currentDate = LocalDate.now()
        val currentMonth = YearMonth.now()
        val startDate = currentMonth.minusMonths(100).atStartOfMonth() // Adjust as needed
        val endDate = currentMonth.plusMonths(100).atEndOfMonth() // Adjust as needed
        val firstDayOfWeek = firstDayOfWeekFromLocale() // Available from the library
        binding.calendarView.setup(startDate, endDate, firstDayOfWeek)
        binding.calendarView.scrollToWeek(currentDate)
    }

    fun refreshTasks() {
        val tasks = MyDatabase.getDataBase().getTodoDao().getAllTask()
        adapter.tasks = tasks
        adapter.notifyDataSetChanged()

    }

}