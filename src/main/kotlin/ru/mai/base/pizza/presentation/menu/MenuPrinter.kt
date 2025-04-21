package ru.mai.base.pizza.presentation.menu

import org.slf4j.Logger
import org.slf4j.LoggerFactory
import org.springframework.boot.CommandLineRunner
import org.springframework.stereotype.Component
import org.springframework.transaction.annotation.Transactional
import ru.mai.base.pizza.domain.Address
import ru.mai.base.pizza.domain.Point
import ru.mai.base.pizza.repository.PointRepository2
import ru.mai.base.pizza.services.AddressService
import ru.mai.base.pizza.services.PointService
import ru.mai.base.pizza.services.UserService

@Component
class MenuPrinter(
    private val service: UserService,
    private val pointService: PointService,
    private val addressService: AddressService,
    private val repo2: PointRepository2
) : CommandLineRunner {
    private val logger: Logger = LoggerFactory.getLogger(MenuPrinter::class.java)

    @Transactional
    override fun run(vararg args: String?) {
        /*    val user = User(
                fullName = "Иванов Иван Иванович",
                birthDate = LocalDate.now().minusYears(10),
                phone = "89123456789",
                socialNetworkLinks = mapOf(
                    "telegram" to "https://t.me/ivanov",
                    "vk" to "https://vk.com/ivanov",
                ),
                password = "password",
                email = "email@mail.ru",
                id = 1
            )

            service.save(user)

            logger.info("USER: ${service.findById(1)}")
            logger.info("USER by email: ${service.findByEmail("email@mail.ru")}")
            logger.info("USER by birthdate: ${service.findByBirthDate(LocalDate.now().minusYears(10))}")
    */

        val address = Address(value = "Москва, ул. Ленина, д. 1")
        val addr = addressService.save(address)

        logger.info("Address after save: $addr")

        val point = Point(
            title = "Magnit",
            address = addr!!,
        )

//        pointService.save(point)
        repo2.save(point)
        logger.info("Point after save: $point")
    }
}