package transport

fun main() {
    println("=== Средневековый транспорт ===")

    val transportList = mutableListOf<Transport>()
    transportList.add(Horse())
    transportList.add(Dragon())
    transportList.add(Boat())
    transportList.add(Teleport())

    for (trans in transportList) {
        trans.describe()
        trans.move()
        trans.specialAbility()
        println()
    }
}