fun main(){
    var arr1 = arrayOf(1,2,3,4,5)
    print("Array creation using ARRAYOF():\n${arr1.contentDeepToString()}")

    var arr2 = Array<Int>(5){1}
    print("\nCreated Array using Array<>():\n${arr2.contentDeepToString()}")

    var arr3 = Array<Int>(5){i->i*2}
    print("\nCreated Array and intialized using LAMBDA FUNTION:\n${arr3.contentDeepToString()}")

    var arr4 = IntArray(5){2}
    print("\nCreated Array using IntArray(){}:\n${arr4.joinToString()}")

    var arr5 = intArrayOf(3,5,1,25,64)
    print("\nCreated Array using inArrayOf():\n${arr5.joinToString()}")

    var arr2D = arrayOf(intArrayOf(2,6),intArrayOf(3,4),intArrayOf(5,7))
    print("\nCreated Two dimensional Array:\n${arr2D.contentDeepToString()}")

    val arr6 = IntArray(5)
    println("\nEnter Values for Array:")
    for(i in 0 until 5){
        print("a[$i] = ")
        arr6[i] = readLine()!!.toInt()
    }

    println("\nEntered Array:\n${arr6.joinToString(", ")}")

    val arr_builtInSort = arr6.copyOf()
    arr_builtInSort.sort()
    print("\n**********************With Built-In Sort Function**********************")
    print("\nSorted:${arr_builtInSort.contentToString()}")

    print("\n\n**********************Without Built-In Sort Function**********************")
    val arr_sort = arr6.copyOf()
    print("\nBefore Sort: ${arr_sort.contentToString()}")

    for (i in 0 until arr_sort.size - 1) {
        for (j in 0 until arr_sort.size - i - 1) {
            if (arr_sort[j] > arr_sort[j + 1]) {
                val temp = arr_sort[j]
                arr_sort[j] = arr_sort[j + 1]
                arr_sort[j + 1] = temp
            }
        }
    }

    print("\nAfter Sorting:${arr_sort.contentToString()}")
}