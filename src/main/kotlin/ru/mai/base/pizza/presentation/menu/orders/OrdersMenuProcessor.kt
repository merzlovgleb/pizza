package ru.mai.base.pizza.presentation.menu.orders

import org.springframework.stereotype.Service
import ru.mai.base.pizza.services.OrdersService
import ru.mai.base.pizza.services.statemachine.States
import ru.mai.base.pizza.services.statemachine.TransmittedData

@Service
class OrdersMenuProcessor<T>(
    private val ordersService: OrdersService
) {
    private val methods: MutableMap<States.Order, (textData: String, transmittedData: TransmittedData<T, States.Order>) -> String> =
        HashMap()


    init {
        methods[States.Order.MAIN_MENU] = ::printMenu
    }

    fun printMenu(textData: String, transmittedData: TransmittedData<T, States.Order>): String {
        OrdersMenuItems.printMenu()
        return "dsadas"
    }

    fun processMenuPoint(textData: String, transmittedData: TransmittedData<T, States.Order>): String {
        return methods[transmittedData.state]?.invoke(textData, transmittedData) ?: throw Exception("wrong key")
    }
}