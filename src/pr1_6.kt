fun arithemetic_ops( a:Int, b: Int, ch:Int): Int{
    when(ch){
        1 -> return a + b
        2 -> return if(a > b) a - b else b - a
        3 -> return a * b
        4 -> return a / b
        else -> return -1
    }
}

fun main(){
    println("Basic Arithmetic operations: -")
    print("Enter first number: ")
    var a = readln().toInt()

    print("Enter second number: ")
    var b = readln().toInt()

    println("Provide from below choices:\n1. Addition\n2. Subtraction\n3. Multiplication\n4. Division")
    var ch = readln().toInt()

    var result = arithemetic_ops(a,b,ch)

    print("Result for the operation you selected: $result")
}