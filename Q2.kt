fun getSecondSmallest(arr: IntArray): Int {
    var smallest = Int.MAX_VALUE
    var secondSmallest = Int.MAX_VALUE
    for (i in arr.indices) {
        if (arr[i] < smallest) {
            secondSmallest = smallest
            smallest = arr[i]
        } else if (arr[i] < secondSmallest && arr[i] != smallest) {
            secondSmallest = arr[i]
        }
    }
    return secondSmallest
}
fun main() {
    val nums = intArrayOf(1, 9, 0, 5, 4, 2)
    println(getSecondSmallest(nums))
}