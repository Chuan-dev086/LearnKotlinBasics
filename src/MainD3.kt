package newLearning
// Day 3 -

// ============================================================
// Part 1: Common operators
// ============================================================
// Operators let you perform calculations or comparisons between variables.
//
// Arithmetic operators:
//   +  addition
//   -  subtraction
//   *  multiplication
//   /  division
//   %  remainder (modulo): the remainder left after division.
//      Example: 10 % 3 gives 1.
//
// Reminder: in Kotlin, dividing two Int values gives an Int result.
// The decimal part is simply discarded.
//   Example: 5 / 2 gives 2, not 2.5.
// To get a decimal result, make at least one of the numbers a decimal:
//   Example: 5.0 / 2 gives 2.5.
//
// Assignment and increment operators:
//   a += 5  is the same as  a = a + 5
//           (-=, *=, /= work the same way)
//   a++     is the same as  a = a + 1  (often used for counting)
//
// Comparison operators (the result is always a Boolean: true or false):
//   >   greater than
//   <   less than
//   >=  greater than or equal to
//   <=  less than or equal to
//   ==  equal to (note: TWO equals signs; a single = is assignment)
//   !=  not equal to
//
// Logical operators:
//   &&  AND: the result is true only if BOTH sides are true.
//   ||  OR:  the result is true if AT LEAST ONE side is true.
//   !   NOT: reverses the value. !true is false.

// The main function is the entry point of the program.
fun main() {

    // The current year. It never changes while the program runs, so we use val.
    val currentYear: Int = 2026

    // The year of birth. Also fixed, so we use val.
    val birthYear: Int = 2001

    // The score will be updated later, so we use var (mutable variable).
    var score: Int = 80

    // Print the starting score.
    // Output: Intial score: 80
    // (Spelling tip: "Initial" is the correct spelling.)
    println("Intial score: $score")

    // Compound assignment: same as score = score + 15.
    // The score changes from 80 to 95.
    score += 15

    // Comparison operator >= gives a Boolean.
    // 95 >= 60 is true, so passed = true.
    val passed: Boolean = score >= 60

    // 95 >= 90 is true, so excellent = true.
    val excellent: Boolean = score >= 90

    // ${...} lets us do a calculation inside a string.
    // 2026 - 2001 = 25
    // Output: My age is 25 years old
    println("My age is ${currentYear - birthYear} years old")

    // Print the updated score.
    // Output: My final score is 95
    println("My final score is $score")

    // Output: Passed: true
    println("Passed: $passed")

    // Output: Excellent: true
    println("Excellent: $excellent")
}