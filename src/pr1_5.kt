fun main(){
    print("Enter month number: ")
    val day = readln().toInt()

    when(day){
        1 -> print("Month: January")
        2 -> print("Month: February")
        3 -> print("Month: March")
        4 -> print("Month: April")
        5 -> print("Month: May")
        6 -> print("Month: June")
        7 -> print("Month: July")
        8 -> print("Month: August")
        9 -> print("Month: September")
        10 -> print("Month: October")
        11 -> print("Month: November")
        12 -> print("Month: December")
        else -> println("Enter month number from 1 to 12!")
    }
}