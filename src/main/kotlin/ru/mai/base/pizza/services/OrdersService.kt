package ru.mai.base.pizza.services

import org.springframework.stereotype.Service
import ru.mai.base.pizza.domain.Order
import ru.mai.base.pizza.presentation.menu.orders.dto.CreateOrderDto
import ru.mai.base.pizza.repository.AddressRepository
import ru.mai.base.pizza.repository.OrdersRepository
import ru.mai.base.pizza.repository.PointRepository
import ru.mai.base.pizza.repository.UserRepository

@Service
class OrdersService(
    private val ordersRepository: OrdersRepository,
    private val userRepository: UserRepository,
    private val pointRepository: PointRepository,
    private val addressRepository: AddressRepository
) {

    fun createOrder(dto: CreateOrderDto) {
        val owner =
            userRepository.findByEmail(dto.ownerEmail)
                ?: throw IllegalArgumentException("Пользователь с id=${dto.ownerEmail} не найден")
        val from = pointRepository.findById(dto.addressFromId)
            ?: throw IllegalArgumentException("Точка с id=${dto.addressFromId} не найдена")
        val to = addressRepository.findById(dto.addressToId)
            ?: throw IllegalArgumentException("Адрес с id=${dto.addressToId} не найден")

        val order = Order(
            owner = owner,
            cost = dto.cost,
            addressFrom = from,
            addressTo = to,
            plannedTimeToDelivery = dto.plannedTimeToDelivery
        )
        ordersRepository.save(order)
    }

    fun getAllOrders(): List<Order> = ordersRepository.findAll()
}