package ru.mai.base.pizza.services.statemachine

import org.springframework.beans.factory.config.ConfigurableBeanFactory
import org.springframework.context.annotation.Scope
import org.springframework.stereotype.Component
import java.util.HashMap

@Scope(value = ConfigurableBeanFactory.SCOPE_PROTOTYPE)
@Component
class DataStorage<T> {
    private val data: MutableMap<String, T> = HashMap()

    fun add(key: String, value: T) {
        data[key] = value
    }

    fun get(key: String): T? {
        return data[key]
    }

    fun delete(key: String) {
        data.remove(key)
    }

    fun clear() {
        data.clear()
    }
}