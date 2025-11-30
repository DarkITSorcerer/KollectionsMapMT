/** 3.	Создать data класс Person, в конструктор он принимает свойства имени,
 *  возраста и должности. В главной функции создать personHashMap
 *  и заполнить его несколькими элементами, где ключом будет целое число – порядковый номер,
 *  значением – объект Person. Вывести полученную коллекцию в консоль.
 * */
fun main() {
    val personCollection = transformToPersonMap()
    personCollection.toPrint()
}
fun HashMap<Int,Person>.toPrint(){
    for (i in this.keys){
        println("$i. ${this[i]!!.name}, ${this[i]!!.age}, ${this[i]!!.role}")
    }
}

data class Person(val name: String, val age: Int, val role: String)
fun transformToPersonMap(): HashMap<Int, Person> {
    var personsMap = hashMapOf<Int, Person>()
    var newName: String
    var newAge: Int
    var newRole: Role
    var position = 1
    while (true) {
        println("Заполните каталог сотрудников\nЖелаете продолжить\n1 - Да\n2 - Нет")
        when (readln()) {
            "1" -> println("Введите Имя")
            "2" -> return personsMap
            else -> {
                println("Неверное значение")
                continue
            }
        }
        newName = readln()
        println("Введите возраст")
        newAge = readln().toInt()
        println("Укажите должность:")
        println("1 - ${Role.Developer}, 2 - ${Role.Medic}, 3 - ${Role.Driver}, 4 - ${Role.Security} ")
        newRole = when (readln().toInt()) {
            1 -> Role.Developer
            2 -> Role.Medic
            3 -> Role.Driver
            4 -> Role.Security
            else -> {
                Role.DoesNotWorked
            }
        }
        personsMap.put(position, Person(newName,newAge, newRole.toString()))
        ++position
    }
}

enum class Role {
    Developer,
    Driver,
    Medic,
    Security,
    DoesNotWorked
}


