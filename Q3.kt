fun containsValue(arr: IntArray, target: Int) {
    var found = false
    for (i in arr.indices) {
        if (arr[i] == target) {
            found = true
            break
        }
    }
    if (found) {
        println("Yes")
    } else {
        println("No")
    }
}

fun main() {
    val nums = intArrayOf(8, 0, 1, 5)
    containsValue(nums, 1)
}