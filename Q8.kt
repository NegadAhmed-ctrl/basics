fun getDistinctNumbers(arr: IntArray) {
    var count = 0
    var result = ""
    for (i in arr.indices) {
        var isRepeated = false
        for (j in 0 until i) {
            if (arr[i] == arr[j]) {
                isRepeated = true
                break
            }
        }
        if (!isRepeated) {
            count++
            result += "${arr[i]} "
        }
    }
    println("The number of distinct numbers is $count")
    println("The distinct numbers are: $result")
}

fun main() {
    val nums = intArrayOf(1, 2, 3, 2, 1, 6, 3, 4, 5, 2)
    getDistinctNumbers(nums)
}