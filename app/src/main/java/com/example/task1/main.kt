package com.example.task1

open class Account(val accountNumber: String, val ownerName: String) {
    private var balance: Double = 0.0

    fun getBalance(): Double {
        return balance
    }

    fun deposit(amount: Double) {
        if (amount > 0) {
            balance += amount
            println("Deposit successful: $amount added. New balance: $balance")
        } else {
            println("Deposit failed: amount must be greater than 0.")
        }
    }

    open fun withdraw(amount: Double) {
        if (amount > 0 && balance >= amount) {
            balance -= amount
            println("Withdrawal successful: $amount withdrawn. Remaining balance: $balance")
        } else {
            println("Withdrawal failed: insufficient funds or invalid amount.")
        }
    }

    fun printInfo() {
        println("Account Number: $accountNumber | Owner: $ownerName | Balance: $balance")
    }
}

    class SavingsAccount(accountNumber: String, ownerName: String) : Account(accountNumber, ownerName) {
        override fun withdraw(amount: Double) {
            if (amount > 500) {
                println("Withdrawal failed: Savings account limit is 500 per transaction.")
            } else {
                super.withdraw(amount)
            }
        }
    }

    class VIPAccount(accountNumber: String, ownerName: String, val transactionFee: Double = 2.0) :
        Account(accountNumber, ownerName) {

        override fun withdraw(amount: Double) {
            val totalAmount = amount + transactionFee
            if (getBalance() >= totalAmount && amount > 0) {
                super.withdraw(totalAmount)
                println("VIP Withdrawal: $amount + fee $transactionFee = $totalAmount total withdrawn.")
            } else {
                println("Withdrawal failed: insufficient funds or invalid amount.")
            }
        }
    }

    fun main() {
        val savings = SavingsAccount("S101", "jubo J.")
        val vip = VIPAccount("V202", "lizi L.")

        savings.deposit(1000.0)
        vip.deposit(1000.0)

        savings.withdraw(300.0)
        savings.withdraw(600.0)

        vip.withdraw(50.0)

        savings.printInfo()
        vip.printInfo()
    }

