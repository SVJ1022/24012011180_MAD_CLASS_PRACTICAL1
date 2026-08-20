fun fact_recursive(n:Int):Int{

    if(n == 0 || n == 1){
        return n
    }

    return n * fact_recursive(n-1)
}

fun main(){
    print("Enter a number to calculate its factorial: ")
    var num = readln().toInt()

    var result = fact_recursive(num)
    print("Factorial of $num = $result")
}