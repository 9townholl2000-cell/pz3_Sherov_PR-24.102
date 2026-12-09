package com.sherov.pz3

/** Одна тренировка: название и длительность в минутах. */
data class Workout(val name: String, val minutes: Int)

/** Сколько минут занимают все тренировки списка. */
fun totalMinutes(workouts: List<Workout>): Int = workouts.sumOf { it.minutes }
