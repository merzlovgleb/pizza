package ru.mai.base.pizza.presentation.menu

@FunctionalInterface
interface InputHelper {
    fun helpWithInput(start: Int, end: Int): Int {
        do {
            println("Привет! Введи число в интервале: [${start}, $end]")

            try {
                val res = readln().toInt()
                if (!(res in start..end)) {
                    continue
                }
                return res
            } catch (e: NumberFormatException) {
                e.printStackTrace()
            }
        } while (true)
    }
}