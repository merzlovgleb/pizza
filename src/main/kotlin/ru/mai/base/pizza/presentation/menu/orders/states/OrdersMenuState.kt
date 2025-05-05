package ru.mai.base.pizza.presentation.menu.orders.states

import org.springframework.stereotype.Component
import ru.mai.base.pizza.domain.Order
import ru.mai.base.pizza.presentation.menu.State
import ru.mai.base.pizza.presentation.menu.orders.OrdersContext
import ru.mai.base.pizza.services.OrdersService

@Component
class OrdersMenuState(
    private val ordersService: OrdersService,
    private val makeOrderState: MakeOrderState
) : State<OrdersContext> {

    companion object {
        val FINAL_STATUSES = listOf(
            Order.OrderStatus.DONE,
            Order.OrderStatus.CANCELLED_BY_CLIENT,
            Order.OrderStatus.CANCELLED_BY_POINT
        )
    }

    override fun showMenu(context: OrdersContext) {
        println(
            """
        
            == Меню заказов ==
            1) Просмотреть все заказы
            2) Просмотреть активные заказы
            3) Просмотреть завершённые заказы
            4) Отсортировать по дате создания
            5) Отсортировать по сумме
            6) Создать заказ
            0) Назад
        """.trimIndent()
        )
        print("Ваш выбор: ")
    }

    override fun handleInput(input: String, context: OrdersContext): State<OrdersContext>? {
        when (input.trim()) {
            "1" -> {
                context.lastOrders = ordersService.getAllOrders()
                context.filteredOrders = context.lastOrders.toMutableList()
                println("\n>> Все заказы:")
                printOrders(context.filteredOrders)
            }

            "2" -> {
                context.lastOrders = ordersService.getAllOrders()
                context.filteredOrders =
                    context.lastOrders.filter {
                        it.status !in FINAL_STATUSES
                    }
                println("\n>> Только активные заказы:")
                printOrders(context.filteredOrders)
            }

            "3" -> {
                context.lastOrders = ordersService.getAllOrders()
                context.filteredOrders = context.lastOrders.filter { it.status in FINAL_STATUSES }
                println("\n>> Только завершённые заказы:")
                printOrders(context.filteredOrders)
            }

            "4" -> {
                val baseList = if (context.filteredOrders.isNotEmpty())
                    context.filteredOrders
                else
                    ordersService.getAllOrders()
                context.filteredOrders = baseList.sortedBy { it.createdAt }
                println("\n>> Заказы, отсортированные по дате создания:")
                printOrders(context.filteredOrders)
            }

            "5" -> {
                val baseList = if (context.filteredOrders.isNotEmpty())
                    context.filteredOrders
                else
                    ordersService.getAllOrders()
                context.filteredOrders = baseList.sortedBy { it.cost }
                println("\n>> Заказы, отсортированные по сумме:")
                printOrders(context.filteredOrders)
            }

            "6" -> {
                return makeOrderState
            }

            "0" -> {
                return null
            }

            else -> {
                println("Неверная команда! Пожалуйста, введите число от 0 до 6.")
            }
        }
        return this
    }

    private fun printOrders(orders: List<Order>) {
        if (orders.isEmpty()) {
            println("[Список заказов пуст]\n")
        } else {
            orders.forEach { order ->
                println("Заказ №${order.id} | Дата: ${order.createdAt} | Сумма: ${order.cost} | Статус: ${order.status}")
            }
            println()
        }
    }
}