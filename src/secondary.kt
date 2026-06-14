class SecondaryCon(val name:String){

    var age = 20

    constructor(name: String,age:Int) : this(name) {
        this.age= age
    }

}

fun main() {
    val s0=SecondaryCon("John")
    val s1 =SecondaryCon("Munna",20)
    println( s1.age)
}