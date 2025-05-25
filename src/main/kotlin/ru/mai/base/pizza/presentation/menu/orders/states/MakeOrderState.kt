package ru.mai.base.pizza.presentation.menu.orders.states

import org.springframework.stereotype.Component
import ru.mai.base.pizza.config.AuthorizationHolder
import ru.mai.base.pizza.presentation.menu.State
import ru.mai.base.pizza.presentation.menu.orders.OrdersContext
import ru.mai.base.pizza.presentation.menu.orders.dto.CreateOrderDto
import ru.mai.base.pizza.services.OrdersService
import java.math.BigDecimal
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.time.format.DateTimeParseException
import java.util.*

@Component
class MakeOrderState(
    private val ordersService: OrdersService,
    private val authorizationHolder: AuthorizationHolder,
) : State<OrdersContext> {

    private var step = OrderCreationStep.SELECT_USER
    private val formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")

    override fun showMenu(context: OrdersContext) {
        CreateOrderMenuItems.printPrompt(step)
    }

    override fun handleInput(input: String, context: OrdersContext): State<OrdersContext>? {
        when (step) {
            OrderCreationStep.SELECT_USER -> {
                context.ownerEmail = input

                step = OrderCreationStep.ENTER_COST
            }

            OrderCreationStep.ENTER_COST -> {
                context.cost = try {
                    BigDecimal(input)
                } catch (e: NumberFormatException) {
                    return retry("Некорректная сумма", context)
                }
                step = OrderCreationStep.SELECT_POINT_FROM
            }

            OrderCreationStep.SELECT_POINT_FROM -> {
                context.addressFromId = UUID.fromString(input)
                    ?: return retry("ID точки отправления должен быть числом", context)
                step = OrderCreationStep.SELECT_ADDRESS_TO
            }

            OrderCreationStep.SELECT_ADDRESS_TO -> {
                context.addressToId = UUID.fromString(input)
                    ?: return retry("ID адреса доставки должен быть числом", context)
                step = OrderCreationStep.ENTER_PLANNED_TIME
            }

            OrderCreationStep.ENTER_PLANNED_TIME -> {
                context.plannedTimeToDelivery = try {
                    LocalDateTime.parse(input, formatter)
                } catch (e: DateTimeParseException) {
                    return retry("Неправильный формат даты/времени", context)
                }
                // Всё заполнено — создаём заказ
                val dto = CreateOrderDto(
                    ownerEmail = context.ownerEmail,
                    cost = context.cost,
                    addressFromId = context.addressFromId,
                    addressToId = context.addressToId,
                    plannedTimeToDelivery = context.plannedTimeToDelivery
                )
                val order = ordersService.createOrder(dto)
                println("\n✅ Заказ успешно создан! ")
                return null
            }
        }
        return this
    }

    private fun retry(message: String, context: OrdersContext): State<OrdersContext> {
        println("Ошибка: $message. Попробуйте ещё раз.")
        return this
    }
}
