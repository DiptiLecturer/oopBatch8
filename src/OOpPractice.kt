class Nhrdf {
    var dep = ""
    var stu = 0
    var level = 0

    fun showText(){
        println("department $dep student $stu level $level")
    }
}

fun main() {
    val nh = Nhrdf()
    nh.dep="Android"
    nh.stu=24
    nh.level=4
    nh.showText()


    val nh2 = Nhrdf()
    nh2.dep="Python"
    nh2.stu=24
    nh2.level=4
    nh2.showText()
    val nh3 = Nhrdf()
    nh3.dep="GDf"
    nh3.stu=24
    nh3.level=3
    nh3.showText()

}