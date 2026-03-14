package models

data class Transaction(
    val name: String,
    val category: String,
    val amount: Double,
    val time: String
)

val transactionList = listOf(
    Transaction("Supermarket", "Groceries", 45.99, "10:30 AM"),
    Transaction("Gas Station", "Fuel", -30.5, "12:15 PM"),
    Transaction("Coffee Shop", "Food & Drinks", 5.75, "8:00 AM"),
    Transaction("Electronics Store", "Electronics", 120.0, "3:45 PM"),
    Transaction("Bookstore", "Books", 25.99, "2:00 PM"),
    Transaction("Restaurant", "Dining", 60.0, "7:30 PM")
)