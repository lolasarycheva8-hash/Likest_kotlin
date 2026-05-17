fun main() {
    val likes = 9

    val lastTwo = likes % 100
    val lastOne = likes % 10

    val word = if (lastOne == 1 && lastTwo != 11) "человеку" else "людям"

    println("Понравилось $likes $word")
}