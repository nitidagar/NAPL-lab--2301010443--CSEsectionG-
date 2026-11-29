fun main() {

    val name: String = "Nitiii"
    val address: String? = null

    println("Non-nullable String: $name")
    println("Nullable String: $address")

    val city: String? = "Delhi"
    println("Safe Call: ${city?.length}")

    val country: String? = null
    val result = country ?: "India"
    println("Elvis Operator: $result")

    val value: String? = null

    try {
        println(value!!.length)
    } catch (e: NullPointerException) {
        println("Null Pointer Exception Caught")
    }
}