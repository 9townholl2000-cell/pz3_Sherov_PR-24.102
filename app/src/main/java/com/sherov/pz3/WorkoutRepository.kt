package com.sherov.pz3

/** Хранит список тренировок приложения. */
class WorkoutRepository {
    val workouts = listOf(
        Workout("Планка", 5),
        Workout("Приседания", 10),
        Workout("Отжимания", 8)
    )
}
