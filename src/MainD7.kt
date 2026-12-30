package newLearning

fun main() {
    // ============================================
    // Part 1: Student Info (Null Safety & Elvis Operator)
    // ============================================

    var studentName: String? = null
    val displayName = studentName ?: "Unknown Student" // Fallback to "Unknown Student" if studentName is null
    println("Report for $displayName")                   // Output: Report for Unknown Student

    // ============================================
    // Part 2: Score Calculation (for Loop & when Expression)
    // ============================================

    var totalScore = 0 // Accumulator to store the sum of all 5 courses

    // Iterate through course IDs 1 to 5
    for (a in 1..5) {
        // Assign a specific score based on the course ID
        val score = when (a) {
            1 -> 95
            2 -> 82
            3 -> 74
            4 -> 60
            5 -> 88
            else -> 0 // Required fallback branch when using 'when' as an expression
        }
        println("Course $a score is $score")
        totalScore += score // Add current course score to totalScore
    }
    println("Total score is $totalScore") // Output: Total score is 399

    // ============================================
    // Part 3: Average & Grade Evaluation
    // ============================================

    val averageScore = totalScore / 5.0 // Divide by 5.0 (Double) to preserve decimal precision (79.8)

    // Determine letter grade using range checks ('in')
    val grade = when (averageScore) {
        in 90.0..100.0 -> "A"
        in 80.0..<90.0 -> "B" // Open-ended range (< 90.0) prevents gaps for decimals like 89.95
        in 60.0..<80.0 -> "C" // 79.8 matches this range -> "C"
        else -> "F"
    }
    println("The average score is $averageScore") // Output: The average score is 79.8
    println("The grade is $grade")                // Output: The grade is C

    // Single-line if-else statement for final pass/fail status
    if (averageScore >= 60) println("Status: Passed!!") else println("Status: Needs Improvement") // Output: Status: Passed!!
}
