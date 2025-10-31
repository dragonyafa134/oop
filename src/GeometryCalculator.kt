//class GeometryCalculator {
//
//    fun rectangleInfo(ar: Int, br: Int) {
//        val p = 2 * (ar + br)
//        val s = ar * br
//        println("== Прямоугольники ==")
//        println("Прямоугольник $ar x $br")
//        println("Периметр: $p ")
//        println("Площадь: $s")
//
//        if (p == s)
//            println("Удивительно! Периметр равен площади")
//    }
//
//    fun triangleInfo(a: Int, b: Int, c: Int){
//        println("== Треугольники ==")
//        if ((a * a + b * b == c * c) || (a * a + c * c == b * b) || (b * b + c * c == a * a)) {
//            println("Треугольник со сторонами $a, $b, $c является прямоугольным")
//        }else{
//            println("Это не прямоугольный треугольник")
//        }
//        println("Периметр: ${a+b+c}")
//    }
//
//    fun circleInfo(r: Double) {
//        val c = 2 * 3.14 * r
//        val a = 3.14 * r * r
//        println("== Окружности ==")
//        println("Окружность с радиусом: $r")
//        println("Длина окружности: $c" )
//        println("Площадь: $a")
//    }
//}
//
//fun main() {
//    val calculator = GeometryCalculator()
//
//    calculator.rectangleInfo(4, 4)
//    calculator.triangleInfo(3, 4, 5)
//    calculator.circleInfo(5.0)
//}
//
