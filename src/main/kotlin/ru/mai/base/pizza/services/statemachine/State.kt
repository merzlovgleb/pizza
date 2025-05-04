package ru.mai.base.pizza.services.statemachine

class States {
    enum class Common {
        MAIN_MENU
    }

    enum class Order {
        MAIN_MENU,
        CART,
        DELIVERY,
        CHECKOUT,
        DONE,
    }

    enum class SelectDishes {
        MAIN_MENU,
        SELECTING,
        COMPLETED
    }
}