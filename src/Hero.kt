
//class Hero {
//    var name : String = "Неизвестный"
//    var gender : String = "Не указан"
//    var role : String = "Бродяга"
//    var hp : Int = 100
//    var mp : Int = 50
//    var lvl : Int = 0
//    var sti = "Неизвестный"
//
//    fun  sayHello(){
//        println("Я - ${name} мой путь только начинается! ")
//    }
//
//    fun showStats(){
//        println("Имя: $name | Класс: $role | HP: $hp | MP: $mp | Level: $lvl | Element: $sti")
//    }
//
//    fun meditate(){
//        println("$name медитирует..")
//        mp += 20
//        println("Мана восстановлена! Текущая мана $mp")
//    }
//
////    fun takeDamage(){
////        println("$name получает урон")
////        hp -= 10
////        println("Осталось здоровья $hp")
////    }
//
//    //Самостоятельные методы
//    fun castSpell() {
//        mp -= 10
//        if (mp > 0) {
//            println("Лечусь! Востановлено здоровья. Потраченно $mp маны")
//        }else {
//            println("Магия под запретом")
//        }
//    }
//
//    fun heal(){
//        hp += 10
//        mp -= 10
//        if (mp > 0) {
//            println("Лечусь! Востановлено здоровья. Потраченно 10 маны \nЗдоровья: $hp | Мана: $mp")
//        }else {
//            println("Недостаточно маны! У вас только 0")
//        }
//    }
//
//    fun greet(name: String){
//        println("Привет $name")
//    }
//
//    fun die(){
//        if (hp < 0 )
//            println("Герой умер")
//    }
//    fun takeDamage(amount : Int){
//        println("$name получает $amount уронa!")
//        hp -= amount
//        die()
//        if (hp < 0 ) hp = 0
//        println("Осталось здоровья $hp")
//    }
//
//    fun attack(enemy: Enemy, damage: Int){
//        println("$name атакует врага ${enemy.name}")
//        enemy.takeDamage(damage)
//    }
//
//    fun castSpellOn(enemy: Enemy, spellName: String, damage: Int){
//        println("$name использует заклинание $spellName Против ${enemy.name}")
//        if (sti == enemy.sti){
//            println("Стихии совпадают урон снижен")
//            var re = damage / 2
//            enemy.takeDamage(re)
//        }else{
//            enemy.takeDamage(damage)
//        }
//        mp-=10
//        if (mp<0) mp = 0
//        println("Осталось маны $mp")
//    }
//    fun duel (opp: Hero){
//        println("Дуэль между $name и ${opp.name} начинается")
//        println("$name атавкует первым")
//        opp.takeDamage(15)
//        println("${opp.name} отвечает")
//        this.takeDamage(15)
//        println("Дуэль завершен")
//        println("Состояние героев")
//        this.showStats()
//        opp.showStats()
//    }
//}
//
