fun main(){
    print("Enter size of the array you want to create: ")
    val sz = readLine()!!.toInt()
    var arr = IntArray(sz)

    println("Enter values for array:")
    for(i in 0 until sz){
        print("a[$i] = ")
        arr[i] = readLine()!!.toInt()
    }

    var mx = arr[0]
    for(i in 1 until sz){
        if(arr[i] > mx){
            mx = arr[i]
        }
    }

    print("Maximum number if ArrayList: $mx")
}