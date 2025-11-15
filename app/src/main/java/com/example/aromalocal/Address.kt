package com.example.aromalocal

data class Address(
    var label: String,
    var contactName: String,
    var street: String,
    var neighborhood: String,
    var state: String,
    var postalCode: String,
    var instructions: String,
    var isDefault: Boolean
) {
    val fullAddress: String
        get() {
            val mainLine = listOf(street, neighborhood)
                .filter { it.isNotBlank() }
                .joinToString(", ")

            val secondLine = listOf(state, postalCode)
                .filter { it.isNotBlank() }
                .joinToString(" ")

            return if (secondLine.isBlank()) mainLine else "$mainLine\n$secondLine"
        }
}
