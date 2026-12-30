package newLearning

fun main() {
    // ============================================
    // Part 1: 基础语法演示 (Basic Loop Syntax)
    // ============================================

    // 1. Basic range: Print 1 to 5 (inclusive)
    // 【闭区间】1..5 表示包含起始值 1 和结束值 5（即 1, 2, 3, 4, 5）
    for (i in 1..5) {
        println("Count: $i")
    }

    // 2. Exclusive range: Print 1 to 4 (excludes the last number)
    // 【半开区间】1 until 5 表示从 1 开始到 5 之前结束，不包含 5（常用于遍历数组/列表索引）
    for (h in 1 until 5) {
        println("Until: $h")
    }

    // 3. Countdown with step: Print 10, 8, 6, 4, 2
    // 【倒序 + 步长】downTo 用于从大到小倒数；step 2 表示每次递减 2（默认步长为 1）
    for (j in 10 downTo 1 step 2) {
        println("Countdown: $j")
    }

    // 4. While-Loop: Check the condition first, then execute the code
    // 【while 循环】先判断条件 (count <= 3) 是否为 true，满足才进入循环体；若一开始就不满足，则一次都不执行
    var count = 1
    while (count <= 3) {
        println("While loop: $count")
        count++ // Don't forget to update the variable! Otherwise, it will become an infinite loop (必须更新计数器，否则条件永远成立导致死循环)
    }

    // 5. do-while: Execute once first regardless of the condition, then check the condition
    // 【do-while 循环】先无条件执行一次 do 代码块，再判断 while 条件。这里 num 初始为 5（不满足 <= 3），但依然会打印一次，随后 num 变成 6 并结束循环
    var num = 5
    do {
        println("Do-While ran once even though num is $num")
        num++
    } while (num <= 3)

    // 6. Loop Control: continue & break
    // 【循环控制】continue 跳过当前这一次循环的剩余代码，直接进入下一次；break 直接终止并跳出整个循环
    for (a in 1..5) {
        if (a == 2) continue // Skip number 2, do not print (当 a 为 2 时，跳过下面的 println，直接进入 a = 3)
        if (a == 4) break    // Exit the loop immediately at 4 (当 a 为 4 时，直接结束整个 for 循环，5 也不会执行)
        println("a = $a")    // Output will only be: a = 1 and a = 3
    }

    println("============================================")

    // ============================================
    // Part 2: 综合实战练习 (Practice Exercises)
    // ============================================

    // Exercise 1: Print all even numbers from 2 to 10
    // 【练习 1：打印偶数】从 2 开始到 10 结束（闭区间），利用 step 2 每次加 2，依次输出 2, 4, 6, 8, 10
    for (b in 2..10 step 2) {
        println("Even Number is $b")
    }

    // Exercise 2: Rocket launch countdown from 5 to 1
    // 【练习 2：发射倒计时】使用 downTo 从 5 倒数到 1，循环完全结束后再打印发射提示
    for (c in 5 downTo 1) {
        println("$c second!!!")
    }
    println("Blast Off !!!") // 循环结束后的收尾输出

    // Exercise 3: Calculate the sum of numbers from 1 to 10 using a while loop
    // 【练习 3：累加求和】使用 while 循环计算 1 + 2 + ... + 10 的总和
    var sum = 0 // 累加器变量：用于保存每次相加后的总和，初始必须为 0
    var d = 1   // 循环控制变量：从 1 开始累加到 10
    while (d <= 10) {
        sum += d // 等价于 sum = sum + d，把当前的 d 累加进 sum
        d++      // 更新变量 d，准备下一轮相加（如果漏写会陷入死循环）
    }
    println("Total sum is $sum") // 循环结束后打印最终结果：Total sum is 55
}
