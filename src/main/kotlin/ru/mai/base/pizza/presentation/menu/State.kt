package ru.mai.base.pizza.presentation.menu

/**
 * Обобщённый интерфейс для состояния.
 * @param C — тип контекста, который хранит всю сквозную информацию.
 */
interface State<C> {
    fun showMenu(context: C)


    fun handleInput(input: String, context: C): State<C>?
}