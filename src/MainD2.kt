package newLearning
// day 2

// ============================================================
// Part 1: The two core keywords: val and var
// ============================================================
// In Kotlin, you only need to remember two keywords to declare a variable.
//
// val (Value): a read-only variable (like a constant).
//   - Once a value is assigned, it cannot be changed.
//   - Similar to real-life things like an ID number or a birth year.
//   - Kotlin recommends using val first, because it makes your code safer
//     and less likely to have bugs.
//
// var (Variable): a mutable variable.
//   - Its content can be changed at any time.
//   - Similar to your age, bank balance, or health points in a game.

// The main function is the entry point of the program.
// Execution starts here when you run it.
fun main() {

    // val = read-only variable. Its value cannot be reassigned later.
    // The type String means this holds text.
    val name: String = "Chuan"

    // Int is a whole number. The birth year will not change, so we use val.
    val year: Int = 2001

    // var = mutable variable. The value can be changed later.
    // The city is declared as var because we will update it below.
    var city: String = "Penang"

    // Boolean can only be true or false.
    // It is a var because we will change it to false later.
    var isLearning: Boolean = true

    // $name inserts the value of the variable into the string.
    // Output: My name is Chuan
    println("My name is $name")

    // Output: I born is 2001
    // (Grammar tip: "I was born in $year" would be more natural English.)
    println("I born is $year")

    // Output: I live in Penang
    println("I live in $city")

    // Reassign the var with a new value.
    // Do not write "var" again when changing an existing variable.
    city = "Penang Island"

    // The variable now holds the new value.
    // Output: I live in Penang Island
    println("I live in $city")

    // Output: Is Learning: true
    println("Is Learning: $isLearning")

    // Change the Boolean from true to false.
    isLearning = false

    // Output: Is Learning: false
    println("Is Learning: $isLearning")
}