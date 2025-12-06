package transport

class Horse(name: String = "Лошадь", speed: Int = 30, capacity: Int = 1) : Transport(name, speed, capacity) {
    override fun describe() {
        println("Это верный скакун")
        super.describe()
    }

    override fun move() {
        println("$name скачет по равнинам")
    }

    override fun specialAbility() {
        println("$name может ускориться в бою")
    }
}