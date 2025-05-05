package ru.mai.base.pizza.presentation.menu.orders.states

enum class OrderCreationStep(val description: String) {
    SELECT_USER("Выбор пользователя (введите ID пользователя)"),
    ENTER_COST("Ввод стоимости заказа (например, 250.75)"),
    SELECT_POINT_FROM("Выбор точки отправления (введите ID точки)"),
    SELECT_ADDRESS_TO("Выбор адреса доставки (введите ID адреса)"),
    ENTER_PLANNED_TIME("Ввод планируемого времени доставки (формат yyyy-MM-dd HH:mm)")
}

object CreateOrderMenuItems {

    /**
     * Печатает заголовок и подсказку в зависимости от шага.
     */
    fun printPrompt(step: OrderCreationStep) {
        println()
        println("== Оформление заказа: ${step.description} ==")
        print("> ")
    }

}
