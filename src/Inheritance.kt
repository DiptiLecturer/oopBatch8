open class A {
    fun tasin() {
        println("this is tasin's watch")
    }
    fun abir(){
        println("this is abir's Money")
    }
}

class B : A() {
    fun rahman() {
        println("this is the Rahmans Hand")
    }
}


fun main() {
  val b = B()
    b.tasin()
    b.abir()
}