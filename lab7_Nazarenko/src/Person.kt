package characters

fun main() {
    val blacksmith = NPC(name = "Кузнец Ульфрик", hasQuest = true)
    println(blacksmith.giveQuest())
    blacksmith.trade()

    val dragon = Boss(
        name = "Алдуин",
        hp = 500,
        element = "Огонь",
        phaseCount = 4,
        isFinalBoss = true
    )
    dragon.startPhase(phaseNumber = 2)
    println(dragon.dropLoot())
    dragon.takeDamage(amount = 150)

    val enemy: GameCharacter = Enemy(name = "Джин")
    println(enemy.name)
    (enemy as Enemy).takeDamage(amount = 20)
    enemy.takeDamage(amount = 20)
}