package artifact

class Potion(
    name: String,
    power: Int,
    rarity: String,
    var effectDuration: Int,
    var isConsumable: Boolean
) : MagicItem(name, power, rarity) {
    override fun describe() {
        super.describe()
        println("Длительность эффекта: $effectDuration секунд")
        println("Одноразовое: $isConsumable")
    }

    override fun use(): String {
        return if (isConsumable) {
            "Вы выпили зелье $name, эффект длится $effectDuration секунд"
        } else {
            "Вы применили многоразовое зелье $name, эффект длится $effectDuration секунд"
        }
    }
}