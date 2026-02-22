package com.route.todoc43.utils

import java.util.Calendar

var Calendar.year: Int
    get() = get(Calendar.YEAR)
    set(_) = Unit

var Calendar.month: Int
    get() = get(Calendar.MONTH)
    set(_) = Unit

var Calendar.day: Int
    get() = get(Calendar.DAY_OF_MONTH)
    set(_) = Unit

fun Calendar.format() = "${day}/${month + 1}/${year}"

