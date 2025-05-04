package ru.mai.base.pizza.services.statemachine

class TransmittedData<T, K> {
    var state: K? = null
    val dataStorage: DataStorage<T> = DataStorage<T>();
}