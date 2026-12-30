package newLearning

fun main() {
    // ============================================
    // Part 1: if-else 条件判断 (Conditional Statements & Expressions)
    // ============================================

    // 1. if-else Expression (Single-line ternary replacement)
    // 【if-else 表达式】Kotlin 中没有三元运算符 (a ? b : c)，而是直接用单行 if-else 返回值并赋给变量
    val score2: Int = 85
    val result = if (score2 >= 60) "Passed" else "Failed" // 条件成立返回 "Passed"，否则返回 "Failed"
    println(result) // Output: Passed

    // 2. Multi-branch if-else if-else Statement
    // 【多分支条件判断】按顺序从上往下检查条件，只要命中其中一个分支，就会执行对应代码并跳过其余所有分支
    if (score2 >= 90) {
        println("Grade A")
    } else if (score2 >= 60) {
        println("Grade B") // score2 为 85，不满足 >= 90，但满足 >= 60，因此执行此分支
    } else {
        println("Grade C")
    }

    // ============================================
    // Part 2: when 多路分支 (Replacing switch-case)
    // ============================================

    // 3. Basic when Statement (Single value, multiple values, and range matching)
    // 【when 基础用法】替代传统语言的 switch，且不需要写 break（匹配成功后自动结束）
    val day = 3

    when (day) {
        1 -> println("Monday")                  // 匹配单个值
        2 -> println("Tuesday")
        3 -> println("Wednesday")               // day 为 3，命中此分支并输出 Wednesday
        4, 5 -> println("Almost Weekend")       // 逗号分隔：匹配多个值中的任意一个（4 或 5）
        in 6..7 -> println("Weekend")           // in 区间匹配：判断是否在 6 到 7 之间（包含 6 和 7）
        else -> println("Invalid day")          // 兜底分支：以上所有条件都不满足时执行
    }

    // 4. when as an Expression (Assigning result directly to a variable)
    // 【when 表达式】直接将匹配结果赋值给变量 level；作为表达式使用时，必须包含 else 分支以覆盖所有可能
    val score1 = 99
    val level = when (score1) {
        in 90..100 -> "Excellent" // 99 落在 90..100 区间内，返回 "Excellent"
        in 60..89 -> "Passed"
        else -> "Failed"          // 必填的兜底分支，确保变量 level 一定能拿到值
    }
    println("Your level is $level") // Output: Your level is Excellent

    // 5. Grade Calculator using when Expression
    // 【实战练习：成绩等级转换】利用区间匹配将具体分数映射为对应的字母等级
    val newScore: Int = 95
    val grade = when (newScore) {
        in 90..100 -> "A" // 95 命中此区间，grade 赋值为 "A"
        in 80..89 -> "B"
        in 60..79 -> "C"
        else -> "F"       // 低于 60 分（或超出范围）统一返回 "F"
    }
    println("Your score is $newScore and your grade is $grade") // Output: Your score is 95 and your grade is A

    // ============================================
    // Part 3: 布尔值判断 (Boolean Condition Check)
    // ============================================

    // 6. Direct Boolean Evaluation
    // 【布尔条件简化】布尔变量本身就是 true 或 false，直接写 if (isRaining) 即可，无需写成 if (isRaining == true)
    val isRaining: Boolean = true
    if (isRaining) {
        println("Bring an umbrella")   // isRaining 为 true 时执行
    } else {
        println("Enjoy the sunshine")  // isRaining 为 false 时执行
    }
}
