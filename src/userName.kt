class UserRegistration(username: String, password: String) {
    init {
        if (username.length < 5) {
            println("username is too short")
        }
        if (password.length < 8) {
            println("Password is too short")
        }
        if (username.length >= 5 && password.length >= 8) {
            println("Registration Successful")
        }
    }
}

fun main() {
    val userOne = UserRegistration("Aminul", "12345")
    val userTwo = UserRegistration("Amin", "1234566")
}