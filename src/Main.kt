// Declare the package this file belongs to.
// "newLearning" is just a folder/namespace name used to organize your code.
package newLearning

// The main function is the entry point of a Kotlin program.
// When you run the program, execution starts here.
fun main() {

    // println() prints the text and then moves the cursor to a new line.
    // Output: Hello World !!
    println("Hello World !!")

    // Another println(): prints on its own line.
    // Output: Hi, Kotlin!
    println("Hi, Kotlin!")

    // Text inside double quotes "..." is a String (a sequence of characters).
    // Output: This is my first day
    println("This is my first day")

    // print() prints the text but does NOT move to a new line.
    // The next output will continue right after this text.
    print("Hello World, This is my first day in Kotlin")

    // Because the previous line used print(), this text appears
    // directly after it on the same line, with no space in between.
    // Also, there is no line break at the end, since this is print() as well.
    print("My name is Chuan")
}