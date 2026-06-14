interface Father {
    fun property() {
        println("Fathers Property")
    }
    fun advice() {
        println("Fathers Advice")
    }
}

interface Mother {
    fun property() {
        println("Mothers Property")
    }
    fun advice() {
        println("Mothers Advice")
    }

}
class Child : Father, Mother {
    override fun property() {
        super<Father>.property()
        super<Mother>.property()
    }
    override fun advice() {
        super<Mother>.advice()
        super<Father>.advice()
    }
}

fun main() {


    val child = Child()

    child.advice()
    println()

    child.property()
}