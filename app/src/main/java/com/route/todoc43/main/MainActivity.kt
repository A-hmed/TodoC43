package com.route.todoc43.main

import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.route.todoc43.R
import com.route.todoc43.add_task_bottom_sheet.AddTaskFragment
import com.route.todoc43.databinding.ActivityMainBinding
import com.route.todoc43.main.fragments.list_fragment.ListFragment
import com.route.todoc43.main.fragments.settings_fragment.SettingsFragment

class MainActivity : AppCompatActivity() {
    lateinit var binding: ActivityMainBinding
    val listFragment = ListFragment()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        initListeners()
        showFragment(listFragment)
    }

    private fun initListeners() {
        binding.fab.setOnClickListener {
            val addTaskFragment = AddTaskFragment(onAddClickListener = {
                listFragment.refreshTasks()
            })
            addTaskFragment.show(supportFragmentManager, null)
        }
        binding.bottomNavigation.setOnItemSelectedListener {
            when (it.itemId) {
                R.id.listTab -> {
                    showFragment(listFragment)

                }

                R.id.settingsTab -> {
                    showFragment(SettingsFragment())
                }

            }
            return@setOnItemSelectedListener true
        }
    }



    private fun showFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, fragment, null)
            .commit()
    }
}