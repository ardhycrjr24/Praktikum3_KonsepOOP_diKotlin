class Person(val firstName: String, val age: Int) {
    init {
        println("Objek Person dibuat dengan nama: $firstName dan umur: $age")
    }
}

fun main() {
    val p = Person("Andi", 20)
}
