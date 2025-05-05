package ru.mai.base.pizza.presentation.menu.orders

import org.springframework.boot.CommandLineRunner
import org.springframework.stereotype.Component
import ru.mai.base.pizza.presentation.menu.State
import ru.mai.base.pizza.presentation.menu.orders.states.OrdersMenuState

@Component
class OrdersMenuRunner(
    private val initialState: OrdersMenuState
) : CommandLineRunner {

    override fun run(vararg args: String?) {
        val context = OrdersContext()
        var currentState: State<OrdersContext>? = initialState

        while (currentState != null) {
            currentState.showMenu(context)
            val input = readlnOrNull() ?: ""
            currentState = currentState.handleInput(input, context)
        }

        println("Возвращаемся в главное меню...")
    }
}