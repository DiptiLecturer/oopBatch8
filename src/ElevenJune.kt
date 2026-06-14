open class FirstLevel {
    fun firstLevel() {
        println("First Level")
    }
}
open class SecondLevel : FirstLevel() {
    fun secondLevel() {
        println("Second Level")
    }
}
class ThirdLevel:SecondLevel() {
    fun thirdLevel() {
        println("Third Level")
    }
}
fun main(args: Array<String>) {
    val secondLevel = SecondLevel()
    val thirdLevel = ThirdLevel()
}