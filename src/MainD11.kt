fun main() {
    // 1. Primary constructor with default argument: passing both arguments vs. relying on default 'age = 1'
    val doggy1 = Newdog("Doggy", 6)
    val doggy2 = Newdog("Buggy")
    doggy1.bark()
    doggy2.bark()

    // 2. Instantiating a class with an 'init' block (runs automatically upon object creation)
    val student = Student("ChuanHan", 25)

    // 3. Testing custom setter (clamping values between 0 and 100) and custom getter (computed property)
    val phone = Phone("Huawei")
    phone.battery = -50 // Triggers custom setter -> clamped to 0
    println("Battery: ${phone.battery}%, low ? ${phone.isLowBattery}")

    // 4. Testing computed property 'area' (calculated dynamically whenever accessed)
    val area = Rectangle(5.0, 3.0)
    println("The area is ${area.area}")

    // 5. Testing custom setter with validation logic (rejects negative balance)
    val bankAcc = BankAccount("Chuan")
    bankAcc.balance = 500.0 // Valid -> updates 'field' to 500.0
    println("The balance is ${bankAcc.balance}")
    bankAcc.balance = -100.0 // Invalid -> prints warning and keeps previous balance (500.0)
    println("The balance is ${bankAcc.balance}")
}

// Primary constructor: declares properties ('val'/'var') directly in the class header
// Note: 'NewDog' (PascalCase) is the standard naming convention for classes
class Newdog(val name: String, var age: Int = 1) {
    fun bark() {
        println("$name (age $age) says: Woof!")
    }
}

// Initializer block ('init'): executes setup code immediately when an instance is created
class Student(val name: String, var score: Int) {
    init {
        println("Created student: $name with score $score")
    }
}

class Phone(val brand: String) {
    var battery: Int = 100
        // Custom setter: intercepts assignment and uses 'field' (backing field) to store the clamped value
        set(value) {
            field = when {
                value > 100 -> 100
                value < 0 -> 0
                else -> value
            }
        }

    // Computed property with custom getter: evaluates dynamically without storing extra data in memory
    val isLowBattery: Boolean
        get() = battery < 20
}

class Rectangle(val width: Double, val height: Double) {
    // Computed property: recalculates the area every time 'area' is read
    val area: Double
        get() = width * height
}

class BankAccount(val owner: String) {
    var balance: Double = 0.0
        // Custom setter with validation: only updates 'field' if the incoming 'value' is non-negative
        set(value) {
            if (value < 0) {
                println("Balance cannot be negative!")
            } else {
                field = value
            }
        }
}
