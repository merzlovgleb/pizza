package ru.mai.base.pizza.presentation.menu

import org.springframework.boot.CommandLineRunner
import org.springframework.stereotype.Component
import ru.mai.base.pizza.presentation.menu.common.MenuProcessor
import ru.mai.base.pizza.presentation.menu.orders.OrdersMenuProcessor
import ru.mai.base.pizza.services.statemachine.States
import ru.mai.base.pizza.services.statemachine.TransmittedData

@Component
class MenuHandler(
    private val menuProcessor: MenuProcessor,
    private val ordersMenuProcessor: OrdersMenuProcessor<Any>
) : CommandLineRunner, InputHelper {
    override fun run(vararg args: String) {
        var td = TransmittedData<Any, States.Common>()
        td.state = States.Common.MAIN_MENU
        menuProcessor.processMenuPoint(td)

        val result = helpWithInput(1, 5)

        var td2 = TransmittedData<Any, States.Order>()
        td2.state = States.Order.MAIN_MENU
        ordersMenuProcessor.processMenuPoint(result.toString(), td2)
    }
}