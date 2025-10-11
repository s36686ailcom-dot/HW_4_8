package com.example.hw_4_1.data.model

data class Account (
    val id:  String? = null,
    val name: String? = null,
    val curencu: String? = null,
    val balance: Int? = null,
    val isAktive: Boolean? = null,
)
 val accounts = listOf(
    Account("1", "Alice", "USD", 1000, true),
    Account("2", "Bob", "EUR", 1500, false),
    Account("3", "Charlie", "USD", 200, true),
    Account("4", "Diana", "GBP", 5000, true),
    Account("5", "Ethan", "JPY", 10000, false),
    Account("6", "Fiona", "USD", 300, true),
    Account("7", "George", "EUR", 750, true),
    Account("8", "Hannah", "GBP", 620, false),
    Account("9", "Ian", "CAD", 450, true),
    Account("10", "Jane", "USD", 890, true),
    Account("11", "Karl", "EUR", 100, false),
    Account("12", "Laura", "USD", 3500, true),
    Account("13", "Mike", "JPY", 2000, true),
    Account("14", "Nina", "GBP", 420, false),
    Account("15", "Oscar", "CAD", 910, true),
    Account("16", "Paula", "USD", 780, true),
    Account("17", "Quinn", "EUR", 670, false),
    Account("18", "Rachel", "GBP", 150, true),
    Account("19", "Steve", "USD", 2600, false),
    Account("20", "Tina", "JPY", 9900, true),
)