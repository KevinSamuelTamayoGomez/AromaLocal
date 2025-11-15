package com.example.aromalocal

object AddressManager {

    private val addresses = mutableListOf<Address>()

    fun getAddresses(): List<Address> = addresses

    fun addAddress(address: Address) {
        if (address.isDefault) {
            clearDefault()
        }
        addresses.add(address)
    }

    fun updateAddress(index: Int, newAddress: Address) {
        if (index !in addresses.indices) return

        if (newAddress.isDefault) {
            clearDefault()
        }
        addresses[index] = newAddress
    }

    fun removeAt(index: Int) {
        if (index !in addresses.indices) return

        val removedWasDefault = addresses[index].isDefault
        addresses.removeAt(index)

        // Si borraste la predeterminada y aún quedan, marca la primera como default
        if (removedWasDefault && addresses.isNotEmpty()) {
            addresses[0].isDefault = true
        }
    }

    private fun clearDefault() {
        addresses.forEach { it.isDefault = false }
    }
}
