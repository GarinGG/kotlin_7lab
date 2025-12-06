package transport

class Dragon(name: String = "Дракон", speed: Int = 80, capacity: Int = 2) : Transport(name, speed, capacity) {
    override fun describe() {
        println("Это могучее крылатое существо")
        super.describe()
    }

    override fun move() {
        println("$name летит высоко над землёй")
    }

    override fun specialAbility() {
        println("$name дышит огнём и перевозит героя по воздуху")
    }
}