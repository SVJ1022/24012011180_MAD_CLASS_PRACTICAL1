fun main(){
    println("Enter a number to check odd or even: ")
    var num = readln().toInt()

    if(num % 2 == 0)
        println("Number is even")
    else
        println("Number is odd")
}