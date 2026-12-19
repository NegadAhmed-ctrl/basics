fun analyzeScores(scores: IntArray) {
    var sum = 0
    for (i in scores.indices) {
        sum += scores[i]
    }
    val average = sum.toDouble() / scores.size
    var above = 0
    var below = 0
    var equal = 0

    for (i in scores.indices) {
        if (scores[i] > average) {
            above++
        } else if (scores[i] < average) {
            below++
        } else {
            equal++
        }
    }
    println("Above average: $above")
    println("Below average: $below")
    println("Equal average: $equal")
}

fun main() {
    val scores = intArrayOf(8, 5, 1, 3)
    analyzeScores(scores)
}