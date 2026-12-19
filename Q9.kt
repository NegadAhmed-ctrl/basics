fun countGeneral(arr: IntArray) {
    for (i in arr.indices) {
        var isChecked = false
        for (j in 0 until i) {
            if (arr[i] == arr[j]) {
                isChecked = true
                break
            }
        }

        if (!isChecked) {
            var count = 0
            for (k in arr.indices) {
                if (arr[k] == arr[i]) {
                    count++
                }
            }
            println("${arr[i]}->$count")
        }
    }
}

fun main() {
    val nums = intArrayOf(1, 2, 3, 1, 3, 6)
    countGeneral(nums)
}