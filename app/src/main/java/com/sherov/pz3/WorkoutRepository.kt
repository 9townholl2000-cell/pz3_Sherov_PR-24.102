package com.sherov.pz3

/** Хранит список тренировок приложения. */
class WorkoutRepository {
    val workouts = listOf(
        Workout("Планка", 5),
        Workout("Приседания", 10),
        Workout("Отжимания", 8)
    )

    /** Находит тренировку по названию без учёта регистра. */
    fun find(name: String): Workout? = workouts.find { it.name.equals(name, ignoreCase = true) }

    /** Самая длинная тренировка. */
    fun longest(): Workout? = workouts.maxByOrNull { it.minutes }
}
