open class Person(
    var firstName: String,
    var lastName: String,
    var age: Int
) {

    // Secondary Constructor
    constructor(firstName: String, lastName: String)
            : this(firstName, lastName, 0)

    open fun display() {
        println("First Name: $firstName")
        println("Last Name: $lastName")
        println("Age: $age")
    }
}


class Student(
    firstName: String,
    lastName: String,
    age: Int,
    var enrollmentNo: String,
    var branch: String,
    var className: String,
    var labBatch: String
) : Person(firstName, lastName, age) {

    // Secondary Constructor
    constructor(
        firstName: String,
        lastName: String,
        age: Int,
        enrollmentNo: String,
        branch: String
    ) : this(
        firstName,
        lastName,
        age,
        enrollmentNo,
        branch,
        "CE",
        "A"
    )

    override fun display() {
        super.display()
        println("Enrollment No: $enrollmentNo")
        println("Branch: $branch")
        println("Class: $className")
        println("Lab Batch: $labBatch")
        println("-----------------------------")
    }
}


fun main() {

    val students = ArrayList<Student>()

    students.add(
        Student(
            "Rahul",
            "Sharma",
            20,
            "24012011101",
            "Computer Engineering",
            "CE-A",
            "Batch-1"
        )
    )

    students.add(
        Student(
            "Amit",
            "Patel",
            21,
            "24012011102",
            "Computer Engineering",
            "CE-A",
            "Batch-2"
        )
    )

    students.add(
        Student(
            "Priya",
            "Shah",
            20,
            "24012011103",
            "Computer Engineering",
            "CE-B",
            "Batch-1"
        )
    )

    students.add(
        Student(
            "Neha",
            "Mehta",
            21,
            "24012011104",
            "Computer Engineering",
            "CE-B",
            "Batch-2"
        )
    )

    students.add(
        Student(
            "Karan",
            "Joshi",
            20,
            "24012011105",
            "Computer Engineering",
            "CE-A",
            "Batch-1"
        )
    )

    for (student in students) {
        student.display()
    }
}