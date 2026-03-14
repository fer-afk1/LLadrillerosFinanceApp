package models

data class User(
    val name: String,
    val balance: Double
)

val currentUser = User(
    name = "Juan",
    balance = 1250.50
)