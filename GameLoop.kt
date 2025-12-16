package lessson9
import Za4et.Item
import Za4et.ItemType
import kotlin.enums.enumEntries
import kotlin.random.Random
import kotlin.random.Random.Default.nextDouble
import kotlin.random.Random.Default.nextInt



fun main (){
    val gameTime = GameTime()
        // создание игрового времени, которое будет считать всё время и delta
    val player = Player(
        x = 0.0,
        speed = 2.0,
        health = 100,
        baseAttack = 35,
        name = "Oleg"
    )

    val enemy = Enemy(
        health = 100,
        baseAttack = 35,
        x = nextDouble(25.0, 110.0),
        speed = -2.0,
        id = 1
    )

    player.printPosition()
    enemy.printPosition()

    println("Запуск игрового уровня")

    while (true){
        gameTime.update()
        //обновляем время: deltaTimeSeconds и totalTimeSeconds
        val dt = gameTime.deltaTimeSeconds
        //локальная переменная считающая дельту

        player.update(dt)
        enemy.update(dt)
        //Обновляем позиции объектов по времени прошедших за кадр
        // Каждая интерация  цикл while = 1 кадр игровой

        println("Прошло времени: ${"%.3f".format(gameTime.totalTimeSeconds)} сек")
        // форматирование числа - число с 3 знаками после запятой (1.123)
        // "%.3f".format( какое число форматировать)
        player.printPosition()
        enemy.printPosition()
        // проверяем, не столкнулись ли ещё враг и игрок
        val distance = enemy.x - player.x
        //расстояние между ними в горизонтали

        println("расстояние между игроком и врагом: ${"%.3f".format(distance)}")

        //if (gameTime.totalTimeSeconds >= 2.0) {
          //  player.speed *= 2
         //   println("Игрок ускоряется")
      //  }
       // if (gameTime.totalTimeSeconds >= 1.0) {
       //     println("Враг не догнал игрока")
      //      break
   //     }
        if (player.x >= 110.0){
            println("Вы победили всех и дошли до финиша!")
            break // выход из игры досрочно
        }

        if (distance <= 0.0) {
            println("Игрок и враг столкнулись! Бой начинается!")
            continue// выход из цикла досрочно
        }

        //   Thread.sleep(200)
        //Thread - класс, представляющий работу с потоками(главный поток программы)
        // sleep - метод, который весь этот поток приостанавливает.
    }
    if (player.health <=0){
        player.isAlive = false
    }
    if (enemy.health <= 0){
        enemy.isAlive = false
    }
    while (player.isAlive && enemy.isAlive) {
        println("\n=== ХОД $round ===")

        // Ход игрока
        val damage = player.calculateAttackDamage()
        println("${player.name} атакует enemy и наносит $damage урона!")
        enemy.takeDamage(damage)


        // Ход врага (если он еще жив)
        if (enemy.isAlive && player.isAlive) {
            println("\n--- Ход врага ---")
            enemy.attack(player)
        }

        round++


        // Итоги боя
        println("\n=== БОЙ ОКОНЧЕН ===")
        if (player.isAlive) {
            println("ПОБЕДА! Вы победили Enemy!")
        } else {
            println("ПОРАЖЕНИЕ! Enemy победил вас!")
            break
        }
    }
    println("Конец")
}
// 1. ограничение по времени, после которого, если объекты не достигли друг друга, прервать досрочно
// 2. ускорение игрока после 2 секунд старта игры. Т.е. если с момента старта игры прошло 2+ секунды и она за это время не завершилось,
//придать игроку х2 скорость перемещения