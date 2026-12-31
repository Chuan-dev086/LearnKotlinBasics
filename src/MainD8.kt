package newLearning

fun main() {
    // 1. Calling a function without parameters (can be reused multiple times)
    sayHello()
    sayHello()

    // 2. Calling a function with arguments (passing specific values to parameters)
    greet("Chuan", 25)

    // 3. Calling a function that returns a value and storing it in a variable
    val sum = add(100, 200)
    println("Sum is $sum")

    // 4. Calling a single-expression function
    val sum2 = addShort(200, 900)
    println("Total is $sum2")

    println("-------------------------------------------------")

    // 5. Practice exercises: formatting output, calculating area, and checking a condition
    printTitle("Exercise")

    val area = calculateArea(25.8, 33.2)
    println("Area is $area")

    val realAge = isAdult(22)
    println("The age is $realAge")
}

// Basic function: takes no parameters and returns no value (Unit)
fun sayHello() {
    println("Hello! Welcome to Phase2.0")
}

// Function with parameters: accepts a String and an Int to customize the output
fun greet(name: String, age: Int) {
    println("Hi, $name! You are $age years old")
}

// Function with return value: uses a block body and explicitly returns an Int
fun add(a: Int, b: Int): Int {
    return a + b
}

// Single-expression function: omits curly braces, 'return', and explicit return type (type inference)
fun addShort(c: Int, d: Int) = c + d

// Void/Unit function: prints a formatted section header
fun printTitle(title: String) {
    println("====== $title ======")
}

// Calculation function: takes two Doubles and explicitly returns their product as a Double
fun calculateArea(width: Double, height: Double): Double {
    return width * height
}

// Single-expression boolean function: evaluates the condition and returns true or false
fun isAdult(age: Int) = age >= 18
