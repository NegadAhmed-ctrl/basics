fun selectionSort(arr: IntArray) {
    for (i in 0 until arr.size - 1) {
        var minIndex = i
        for (j in i + 1 until arr.size) {
            if (arr[j] < arr[minIndex]) {
                minIndex = j
            }
        }
        val temp = arr[i]
        arr[i] = arr[minIndex]
        arr[minIndex] = temp
    }
    print("[")
    for (i in arr.indices) {
        print(arr[i])
        if (i < arr.size - 1) {
            print(",")
        }
    }
    println("]")
}
fun main() {
    val nums = intArrayOf(1, 0, 3, 6, 2, 5)
    selectionSort(nums)
}