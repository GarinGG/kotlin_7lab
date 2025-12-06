package artifact

class Relic(
    name: String,
    power: Int,
    rarity: String,
    var origin: String,
    var charges: Int
) : MagicItem(name, power, rarity) {
    override fun describe() {
        super.describe()
        println("Происхождение: $origin")
        println("Заряды: $charges")
    }

    override fun use(): String {
        if (charges > 0) {
            charges -= 1
            return "Использована реликвия $name. Осталось зарядов: $charges"
        } else {
            return "Реликвия $name разряжена!"
        }
    }
}