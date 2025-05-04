package ru.mai.base.pizza.presentation.menu.common

import org.springframework.stereotype.Service
import ru.mai.base.pizza.services.statemachine.States
import ru.mai.base.pizza.services.statemachine.TransmittedData

@Service
class MenuProcessor {
    private val methods: MutableMap<States.Common, () -> Unit> =
        HashMap()

    init {
        methods[States.Common.MAIN_MENU] = MenuItems::printMenu
    }

    fun processMenuPoint(transmittedData: TransmittedData<Any, States.Common>) {
        methods[transmittedData.state]?.invoke() ?: throw RuntimeException("wrong key")
    }
}