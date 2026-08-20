open class Product(
    var name: String,
    var quantity: Int,
    var amount: Double
) {

    // Secondary Constructor
    constructor(name: String, quantity: Int) : this(
        name,
        quantity,
        0.0
    )

    open fun display() {
        println("Product Name: $name")
        println("Quantity: $quantity")
        println("Amount per Quantity: $amount")
    }
}


class Laptop(
    name: String,
    quantity: Int,
    amount: Double,
    var cpuName: String,
    var ramSize: String,
    var hddSize: String
) : Product(name, quantity, amount) {

    // Secondary Constructor
    constructor(
        name: String,
        quantity: Int,
        amount: Double,
        cpuName: String,
        ramSize: String
    ) : this(
        name,
        quantity,
        amount,
        cpuName,
        ramSize,
        "512 GB"
    )

    override fun display() {
        super.display()
        println("CPU: $cpuName")
        println("RAM: $ramSize")
        println("HDD: $hddSize")
        println("-----------------------------")
    }
}


fun main() {

    val laptops = ArrayList<Laptop>()
    laptops.add(
        Laptop(
            "Dell Inspiron",
            2,
            65000.0,
            "Intel i5",
            "8 GB",
            "512 GB SSD"
        )
    )
    laptops.add(
        Laptop(
            "HP Pavilion",
            3,
            72000.0,
            "Intel i7",
            "16 GB",
            "1 TB HDD"
        )
    )
    laptops.add(
        Laptop(
            "Lenovo IdeaPad",
            1,
            58000.0,
            "Ryzen 5",
            "8 GB",
            "512 GB SSD"
        )
    )
    laptops.add(
        Laptop(
            "ASUS Vivobook",
            4,
            78000.0,
            "Intel i7",
            "16 GB",
            "512 GB SSD"
        )
    )
    laptops.add(
        Laptop(
            "Acer Aspire",
            2,
            55000.0,
            "Intel i5",
            "8 GB",
            "512 GB SSD"
        )
    )
    for (laptop in laptops) {
        laptop.display()
    }
}