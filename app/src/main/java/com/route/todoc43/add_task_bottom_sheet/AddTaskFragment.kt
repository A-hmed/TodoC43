package com.route.todoc43.add_task_bottom_sheet

import android.app.DatePickerDialog
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import com.route.todoc43.database.MyDatabase
import com.route.todoc43.database.entities.Task
import com.route.todoc43.databinding.FragmentAddTaskBinding
import com.route.todoc43.utils.day
import com.route.todoc43.utils.format
import com.route.todoc43.utils.month
import com.route.todoc43.utils.year
import java.util.Calendar

class AddTaskFragment(val onAddClickListener: () -> Unit) : BottomSheetDialogFragment() {
    lateinit var binding: FragmentAddTaskBinding
    var selectedDate = Calendar.getInstance()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentAddTaskBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.selectedDate.text = selectedDate.format()
        initListeners()
    }

    fun initListeners() {
        binding.addTaskButton.setOnClickListener {
            if (!validate()) return@setOnClickListener
            selectedDate.clear(Calendar.HOUR)
            selectedDate.clear(Calendar.MINUTE)
            selectedDate.clear(Calendar.SECOND)
            selectedDate.clear(Calendar.MILLISECOND)
            val task = Task(
                title = binding.titleInputLayout.editText?.text.toString(),
                description = binding.descriptionInputLayout.editText!!.text.toString(),
                date = selectedDate.timeInMillis,
                isDone = false
            )
            Log.e("AddTask-AddFragment", "${ selectedDate.timeInMillis}")
            MyDatabase.getDataBase().getTodoDao().addTask(task)
            onAddClickListener() //This line calls a function in mainActivity
            dismiss()
        }

        binding.selectedDate.setOnClickListener {
            val picker =
                DatePickerDialog(
                    requireContext(),
                    { _, year, month, dayOfMonth ->
                        binding.selectedDate.text = "$dayOfMonth/${month + 1}/$year"
                        selectedDate.set(Calendar.YEAR, year)
                        selectedDate.set(Calendar.MONTH, month)
                        selectedDate.set(Calendar.DAY_OF_MONTH, dayOfMonth)
                    },
                    selectedDate.year,
                    selectedDate.month,
                    selectedDate.day
                )

            picker.show()
        }
    }

    fun validate(): Boolean {
        var isValid = true
        if (binding.titleInputLayout.editText!!.text.isEmpty()) {
            binding.titleInputLayout.error = "Please enter a valid title"
            isValid = false
        } else {
            binding.titleInputLayout.error = null
        }

        if (binding.descriptionInputLayout.editText!!.text.isEmpty()) {
            binding.descriptionInputLayout.error = "Please enter a valid description"
            isValid = false

        } else {
            binding.descriptionInputLayout.error = null
        }
        return isValid

    }
}
