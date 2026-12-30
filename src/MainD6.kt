package newLearning

fun main() {
    // ============================================
    // Part 1: Non-nullable vs. Nullable Types
    // ============================================

    // 1. Non-nullable type (String)
    var name: String = "Chuan"
    // name = null // ❌ Compilation error! Because String is non-nullable by default

    // 2. Nullable type (String?)
    var newName: String? = "Lil Chuan"
    newName = null    // ✅ Allowed! Because the type is String? (a nullable String)
    println(newName)  // Output: null

    // ============================================
    // Part 2: Safe Call Operator (?.)
    // ============================================

    // 3. Safe call on null vs. non-null values
    var newNickName: String? = null
    println("The length is ${newNickName?.length}")     // Won't crash! Returns null safely. Output: The length is null

    newNickName = "Han Chuan"
    println("The new length is ${newNickName?.length}") // Non-null, returns length normally. Output: The new length is 9

    // ============================================
    // Part 3: Elvis Operator (?:) - Default Values
    // ============================================

    // 4. Provide a fallback string when null
    val smallName: String? = null
    val displayName = smallName ?: "Guest" // If smallName is null, use "Guest" as default
    println("Hello, $displayName!")        // Output: Hello, Guest!

    // 5. Combine Safe Call (?.) with Elvis Operator (?:)
    val length = smallName?.length ?: 0    // If smallName?.length evaluates to null, default to 0
    println("Length: $length")             // Output: Length: 0

    // ============================================
    // Part 4: Practice Exercise
    // ============================================

    var laNickName: String? = null
    println(laNickName?.length)                        // Safe call on null -> Output: null

    val displayLaNickName = laNickName ?: "Anonymous"  // Fallback to "Anonymous" since laNickName is null
    println("Welcome $displayLaNickName !!")           // Output: Welcome Anonymous !!

    laNickName = "ChuanChuan"                          // Reassign a non-null string
    val laNickNameLength = laNickName?.length ?: 0     // Non-null, returns actual length (10) instead of fallback 0
    println("The length is $laNickNameLength")         // Output: The length is 10
}
