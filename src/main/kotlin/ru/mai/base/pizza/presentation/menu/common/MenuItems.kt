package ru.mai.base.pizza.presentation.menu.common

class MenuItems {
    companion object {
        val items = arrayOf(
            "Посмотреть все заказы",
            "Оформить заказ",
            "Корзина",
            "Посмотреть доступные точки", // найти ближайшую точку будет туть,
            "Войти в панель администратора"
        )

        fun printMenu(){
            items.forEachIndexed { index, item -> println("${index + 1}) $item") }
        }
    }
}