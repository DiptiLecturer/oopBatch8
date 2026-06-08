class Car {
    var brand = ""
    var model = ""
    var year = 0

    fun start() {
        println("$brand $model $year is starting")
    }
}

class Student{
    var id = 0
    var name = ""
    var age = 0
    var address =""

    fun showData(){
        println("I am $name .My id is $id .I am $age y/o , I am from $address")
    }
}

fun main() {

    val studentOne =Student()

    studentOne.id=1
    studentOne.name="Fahim"
    studentOne.age=22
    studentOne.address="SultanGanj"
    studentOne.showData()

    val studentTwo =Student()

    studentTwo.id = 420
    studentTwo.name="A Rahman"
    studentTwo.age= 18
    studentTwo.address="ShadarGhat"
    studentTwo.showData()



    val carOne = Car()
    carOne.brand="Toyota"
    carOne.model="Yaris"
    carOne.year = 2015
    carOne.start()
    val carTwo = Car()
    carTwo.brand="BMW"
    carTwo.model="Series Five"
    carTwo.year = 2010
    carTwo.start()

}