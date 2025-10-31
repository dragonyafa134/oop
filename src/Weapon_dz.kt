//class Weapon_dz {
//    var name : String = "Оружия"
//    var  damage : Int = 10
//    var durability : Int = 100
//    var type : String = "Обычное"
//
//    fun  showInfo(){
//        println("Имя: ${name} | Урон: ${damage} | Прочность: ${durability} | Тип: ${type}")
//    }
//    fun use(){
//        durability -= 10
//        if (durability <= 0)
//            println("Оружия сломано!")
//    }
//    fun upgrade(bouns: Int){
//        damage += bouns
//        println("Урон увеличен на ${bouns}")
//    }
//}
//
//fun  main(){
//    var e = Weapon_dz()
//    e.showInfo()
//    e.use()
//    e.upgrade(100)
//}