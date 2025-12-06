package transport

class Boat(name: String = "Лодка", speed: Int = 20, capacity: Int = 4) : Transport(name, speed, capacity) {
    override fun describe() {
        println("Это водный транспорт")
        super.describe()
    }

    override fun move() {
        println("$name плывёт по воде")
    }

    override fun specialAbility() {
        println("$name может перевозить группу по рекам и озёрам")
    }
}