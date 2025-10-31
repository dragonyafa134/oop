//class Guild {
//    val quest = Quest()
//
//}
//fun  main(){
//    val quest = Quest()
//    println("Введите названия квеста: ")
//    val title = readln()
//    println("Введите время выполнения ( в часах): ")
//    val  duration = readln().toInt()
//    println("Введите награду ( в монетах)")
//    val reward = readln().toInt()
//    println("Введите уровень сложности: ")
//    val  difficulty = readln()
//
//    quest.title = title
//    quest.duration = duration
//    quest.reward = reward
//    quest.difficulty = difficulty
//
//    println("Названия квеста ${quest.title} Время выполнения ${quest.duration } Награда ${quest.reward } Уровень сложности ${quest.difficulty}" )
//    quest.printInfo()
//    quest.init(title = "Охота на тролля" , 3, 500, "Средний")
//    quest.init(
//        title = "Охота на тролля" ,
//        3,
//        500,
//        "Средний")

//    val quests = mutableListOf<Quest>()
//    for (i in 1..3){
//        println("Добавим квест $i")
//        val q = Quest()
//        println("Название: ")
//        val title = readln()
//        println("Время (ч): ")
//        val duration = readln().toInt()
//        println("Награда: ")
//        val reward = readln().toInt()
//        println("Сложность: ")
//        val difficuity =readln()
//        g.init(title,duration,reward,difficuity)
//        quest.add(q)
//        println()
//    }
//    println("Все доступныые квесты: ")
//    for(q in quests){
//        q.printInfo()
//    }
//}


