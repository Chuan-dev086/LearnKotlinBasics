package newLearning

fun main(){
    var dog1 = Dog()
    dog1.name = "Doggy"
    dog1.age = 5
    dog1.bark()
    dog1.introduce()

    var dog2 = Dog()
    dog2.name = "Maxxu"
    dog2.age = 9
    dog2.bark()
    dog2.introduce()

    var phone1 = phone()
    phone1.brand = "Apple"
    phone1.battery = 68
    phone1.showInfo()
    phone1.usePhone()

    var phone2 = phone()
    phone2.brand = "Honor"
    phone2.battery = 94
    phone2.showInfo()
    phone2.usePhone()
}

class Dog{
    var name: String = "Unknown"
    var age: Int = 0

    fun bark(){
        println("$name says: Woof! Woof!")
    }

    fun introduce(){
        println("I am $name, and I am $age years old.")
    }
}

class phone{
    var brand: String = "Unknown"
    var battery: Int = 100

    fun showInfo(){
        println("Brand:$brand,Battery still have $battery %")
    }

    fun usePhone(){
        battery -= 10
        println("Using $brand, Battery left: $battery %")
    }
}