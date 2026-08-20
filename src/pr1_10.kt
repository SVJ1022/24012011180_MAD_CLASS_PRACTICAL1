class Car(
    var type: String,
    var model:String,
    var brand:String,
    var original_price: String,
    var current_price: String,
    var owner:String,
    var miles: Double
){
    init{
        println("Object of class Car is being created!")
    }

    fun carInfo(){
        println("Car Type:$type")
        println("Car Model: $model")
        println("Car Brand: $brand")
        println("Car Original Price: $original_price ")
        println("Car Current Price: ${current_price} ")
        println("No. Of Owners: $owner")
        println("Miles Driven: $miles")
    }
}

fun main(){
    println("Creating Car class object c1 in next line!")
    var c1 = Car(
        "HatchBack",
        "Polo",
        "VolksWagen",
        "15.05 Lakhs",
        "10.10 Lakhs",
        "Rio",
        75000.00
    )
    println("**********Car Information************")
    c1.carInfo()

    println("Creating Car class object c2 in next line!")
    var c2 = Car(
        "Sedan",
        "M4 Competition",
        "BMW",
        "30.0 Lakhs",
        "22.0 Lakhs",
        "Alex",
        55000.0
    )
    println("**********Car Information************")
    c2.carInfo()

    println("\n**********ArrayList of Car************")
    var cArr = ArrayList<Car>()
    cArr.add(Car("SUV","Hilux","Toyota", "25.0 Lakhs","17.25 Lakhs","Lamar", 40000.0))
    cArr.add(Car("SUV","Vogue","Range Rover","4.2 Cr","2.7 Cr","", 90000.0))

    println("\nGetting Information of first car from ArrayList:")
    cArr[0].carInfo()
    println("\nGetting Information of first car from ArrayList:")
    cArr[1].carInfo()
}