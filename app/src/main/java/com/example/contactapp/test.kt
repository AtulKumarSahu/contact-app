package com.example.contactapp


fun main() {
    val customer = Customer("John Doe", 1000.0)
    customer.deposit(500.0)
    customer.withdraw(200.0)
    println("Customer: ${customer.name}")
    println("Balance: ${customer.balance}")



}


data class Customer(val name: String, private var _balance: Double){

    val balance: String
        get() = "Rs:%.2f".format(_balance)

    fun deposit(amount: Double) {
        if (amount > 0) {
            _balance += amount
        } else {
            throw IllegalArgumentException("Deposit amount must be greater than zero")
        }
    }

    fun withdraw(amount: Double) {
        if (amount > 0 && amount <= _balance) {
            _balance -= amount
        } else {
            throw IllegalArgumentException("Invalid withdrawal amount")
        }
    }
}




