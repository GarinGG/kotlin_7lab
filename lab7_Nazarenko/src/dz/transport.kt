package transport

open class Transport(
    var name: String,
    var speed: Int,
    var capacity: Int
) {
    open fun describe() {
        println("Транспорт: $name")
        println("Скорость: $speed")
        println("Вместимость: $capacity человек")
    }

    open fun move() {
        println("$name двигается")
    }

    open fun specialAbility() {
        println("У $name есть особая способность")
    }
}