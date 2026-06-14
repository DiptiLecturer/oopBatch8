interface Payment {
    fun pay(amount: Double)
}
class Bkash : Payment {
    override fun pay(amount: Double) {
        println("Paid $amount using Bkash")
    }
}
class CreditCard : Payment {

    override fun pay(amount: Double) {
        println("Paid $amount using Credit Card")
    }
}
fun main() {
    val payment1 : Payment = Bkash()
    payment1.pay(500.0)
    val payment2: Payment = CreditCard()
    payment2.pay(1200.0)

}