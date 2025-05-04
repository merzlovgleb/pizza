package ru.mai.base.pizza.presentation.menu.orders

class OrdersMenuItems {
    companion object {
        val items = arrayOf(
            "Просмотреть историю заказов",
            "Просмотреть активные заказы",
            "Просмотреть завершенные заказы",
            "Отсортировать по дате создания",
            "Отсортировать по сумме",
        )

        fun printMenu() {
            items.forEachIndexed { index, item -> println("${index + 1}) $item") }
        }

        val cartView = """
            Для формирования корзины выберите товары (передайте их ID)
        """.trimIndent()

        val deliveryView = """
            Укажите адрес доставки
        """.trimIndent()

        val checkoutView = """
            Укажите платежные данные
        """.trimIndent()

        val doneView = """
            Поздравляю! Вы успешно оформили заказ
        """.trimIndent()
    }
}