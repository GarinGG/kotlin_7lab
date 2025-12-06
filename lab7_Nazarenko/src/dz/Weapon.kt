package artifact

class Weapon(
    name: String,
    power: Int,
    rarity: String,
    var damageType: String,
    var isTwoHanded: Boolean
) : MagicItem(name, power, rarity) {
    override fun describe() {
        super.describe()
        println("Тип урона: $damageType")
        println("Требует две руки: $isTwoHanded")
    }

    override fun use(): String {
        return "Наносит $damageType урон силой $power"
    }
}