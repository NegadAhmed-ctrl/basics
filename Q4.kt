fun calculateEven(arr: IntArray): Int {
    var sum = 0
    for (i in arr.indices) {
        if (arr[i] % 2 == 0) {
            sum += arr[i]
        }
    }
    return sum
}
fun main() {
    val nums = intArrayOf(1, 4, 2, 5, -1, 8)
    println(calculateEven(nums))
}