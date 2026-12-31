package newLearning

fun main() {
    // 1. Positional arguments with default values: only passes the required 'name', using defaults for 'greeting' and 'punctuation'
    greet("Chuan")

    // 2. Overriding one default value: passes 'greeting' positionally, while 'punctuation' remains the default ("!!")
    greet("Chuan", "Hi")

    // 3. Overriding all default values: provides custom arguments for every parameter in order
    greet("Chuan", "Welcome", ":(((")

    // 4. Named arguments (skipping middle parameters): sets 'name' and 'punctuation' explicitly, keeping default 'greeting'
    greet(name = "CHUANchuan", punctuation = "???")

    // 5. Named arguments (custom order): arguments can be passed in any order when explicitly named
    greet(punctuation = "...", greeting = "Hey", name = "ChuanOoiOoi")

    // 6. Using all default values: calls the function with no arguments
    orderCoffee()

    // 7. Overriding the first parameter positionally: sets 'type' to "Latte", keeping default 'size' and 'addMilk'
    orderCoffee("Latte")

    // 8. Using a named argument for a specific option: overrides only 'addMilk' without needing to specify 'type' or 'size'
    orderCoffee(addMilk = true)

    // 9. Explicit named arguments for clarity: improves readability, especially when passing boolean flags
    orderCoffee(type = "Mocha", size = "Large", addMilk = false)
}

// Function with default parameter values: 'name' is required, while 'greeting' and 'punctuation' are optional
fun greet(name: String, greeting: String = "Hello", punctuation: String = "!!") {
    println("$greeting, $name$punctuation")
}

// Function where all parameters have defaults: allows flexible combinations when calling the function
fun orderCoffee(type: String = "Americano", size: String = "Medium", addMilk: Boolean = false) {
    println("Order: $size $type, addMilk = $addMilk")
}
