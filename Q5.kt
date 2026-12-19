fun assignGrades(scores: IntArray) {
    var best = scores[0]
    for (i in 1 until scores.size) {
        if (scores[i] > best) {
            best = scores[i]
        }
    }
    for (i in scores.indices) {
        val grade = if (scores[i] >= best - 10) {
            "A"
        } else if (scores[i] >= best - 20) {
            "B"
        } else if (scores[i] >= best - 30) {
            "C"
        } else if (scores[i] >= best - 40) {
            "D"
        } else {
            "F"
        }
        println("Student${i + 1}score is ${scores[i]}and grade is $grade")
    }
}
fun main() {
    val scores = intArrayOf(40, 55, 70, 58)
    assignGrades(scores)
}