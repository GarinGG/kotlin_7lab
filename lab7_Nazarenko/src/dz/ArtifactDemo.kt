package artifact

fun main() {
    println("=== Система магических артефактов ===")

    val artifactList = mutableListOf<MagicItem>()

    val sword = Weapon("Огненный клинок", 50, "Epic", "огонь", true)
    val healPotion = Potion("Зелье здоровья", 30, "Common", 60, true)
    val magicPotion = Potion("Эликсир маны", 40, "Rare", 120, false)
    val ancientRelic = Relic("Камень предков", 100, "Epic", "эльфийское", 3)

    artifactList.add(sword)
    artifactList.add(healPotion)
    artifactList.add(magicPotion)
    artifactList.add(ancientRelic)

    for (item in artifactList) {
        item.describe()
        println("Использование: ${item.use()}")
        println()
    }

    println("Дополнительная проверка реликвии:")
    for (i in 1..5) {
        println("Попытка $i: ${ancientRelic.use()}")
    }
}