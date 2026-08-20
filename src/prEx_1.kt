fun main(){
    print("Enter first value: ")
    var a = readLine()!!.toInt()

    print("Enter second value: ")
    var b = readLine()!!.toInt()

    var n1 = a
    var n2 = b

    println("\nValues before swap: $a and $b")
    println("**********Swap Without Third Variable************")
    a = a + b
    b = a - b
    a = a - b
    println("Value after swap $a and $b\n")

    println("\n**********Swap With Third Variable************")

    var temp = n2
    n2 = n1
    n1 = temp
    println("Value after swap $a and $b")
}