package artifact

open class MagicItem(
    var name: String,
    var power: Int,
    var rarity: String
) {
    open fun describe() {
        println("Артефакт: $name")
        println("Сила: $power")
        println("Редкость: $rarity")
    }

    open fun use(): String {
        return "Используется артефакт $name"
    }
}