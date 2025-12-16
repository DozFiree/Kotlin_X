package lessson9


open class GameObject (
    //open - ключевое слово, которое позвоялет наследовать класс
    var x: Double, // x - позиционирование объекта по оси х(Горизонтально)

    var speed: Double, // скорость перемещения объекта(сколько единиц по х объект пройдёт в секунду

){
    open fun update(deltaTimeMillis: Double){
        // open fun -метод, который можно переопределить в наследниках (override)

        x += speed * deltaTimeMillis
        // считаем, сколько единиц по х мы должны пройти за deltaTimeMillis времени
        // Пример:
        // speed = 2.0(2 юнита/сек),  delta = 0.5 сек
        // d = 2.0 * 0.5 = 1.0 (1 юнит за полсекунды)

    }

}

class Player (
    var isAlive: Boolean = true,
    var health: Int,
    var baseAttack: Int,
    x: Double, //x и speed свойствам мы не указываем тип данных, т.к. мы наследуем
    speed: Double, // свойства у родителя
    val name: String
): GameObject(x, speed) {

//: GameObject() - это наследование от родительского класса (т.е где класс с методом open)
fun printPosition(){
    println("Игрок $name находится по x = $x ")
}
    fun calculateAttackDamage(): Int {
        return baseAttack + (equippedWeapon?.damageBonus ?: 0)
    }

}
class Enemy(
    var isAlive: Boolean = true,
    var health: Int,
    var baseAttack: Int,
    x: Double,
    speed: Double,
    val id: Int

) : GameObject(x, speed){

    fun printPosition(){
        println("Враг $id находится по x = $x")
    }
    fun attack(player: Player) {
        // 20% шанс промаха
        if ((1..100).random() <= 20) {
            println("Enemy промахивается!")
            return
        }

        val damage = baseAttack
        println("Enemy атакует ${player.name} и наносит $damage урона!")
        player.takeDamage(damage)
    }
}

