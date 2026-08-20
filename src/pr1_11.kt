class Matrix(
    private val arr: Array<IntArray>,
    private val noOfRow: Int,
    private val noOfCol: Int
) {

    // Operator overloading for +
    operator fun plus(other: Matrix): Matrix {
        val result = Array(noOfRow) { IntArray(noOfCol) }

        for (i in 0 until noOfRow) {
            for (j in 0 until noOfCol) {
                result[i][j] = arr[i][j] + other.arr[i][j]
            }
        }

        return Matrix(result, noOfRow, noOfCol)
    }

    // Operator overloading for -
    operator fun minus(other: Matrix): Matrix {
        val result = Array(noOfRow) { IntArray(noOfCol) }

        for (i in 0 until noOfRow) {
            for (j in 0 until noOfCol) {
                result[i][j] = arr[i][j] - other.arr[i][j]
            }
        }

        return Matrix(result, noOfRow, noOfCol)
    }

    // Operator overloading for *
    operator fun times(other: Matrix): Matrix {

        val result = Array(noOfRow) { IntArray(other.noOfCol) }

        for (i in 0 until noOfRow) {
            for (j in 0 until other.noOfCol) {
                for (k in 0 until noOfCol) {
                    result[i][j] += arr[i][k] * other.arr[k][j]
                }
            }
        }

        return Matrix(result, noOfRow, other.noOfCol)
    }

    // Operator overloading of toString()
    override fun toString(): String {

        var output = "(${noOfRow} x ${noOfCol} Matrix):\n"

        for (i in 0 until noOfRow) {
            for (j in 0 until noOfCol) {
                output += "${arr[i][j]}\t"
            }
            output += "\n"
        }

        return output
    }
}


fun main() {
    

    val matrix1 = Matrix(
        arrayOf(
            intArrayOf(6, 3),
            intArrayOf(9, 0),
            intArrayOf(5, 4)
        ),
        3,
        2
    )

    val matrix2 = Matrix(
        arrayOf(
            intArrayOf(2, 3),
            intArrayOf(-9, 0),
            intArrayOf(0, 4)
        ),
        3,
        2
    )


    println("***************Addition***************")

    print("Matrix:1 ")
    print(matrix1)

    print("Matrix:2 ")
    print(matrix2)

    val addition = matrix1 + matrix2

    println("Addition: $addition")


    println("***************Subtraction***************")

    print("Matrix:1 ")
    print(matrix1)

    print("Matrix:2 ")
    print(matrix2)

    val subtraction = matrix1 - matrix2

    println("Subtraction: $subtraction")


    val matrix3 = Matrix(
        arrayOf(
            intArrayOf(3, -2, 5),
            intArrayOf(3, 0, 4)
        ),
        2,
        3
    )

    val matrix4 = Matrix(
        arrayOf(
            intArrayOf(2, 3),
            intArrayOf(-9, 0),
            intArrayOf(0, 4)
        ),
        3,
        2
    )

    println("***************Multiplication***************")

    print("Matrix:1 ")
    print(matrix3)

    print("Matrix:2 ")
    print(matrix4)

    val multiplication = matrix3 * matrix4

    println("Multiplication: $multiplication")
}