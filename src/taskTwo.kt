import com.sun.jdi.Value

/** 2.	Дан map val people = mutableMapOf(1 to "Иван", 2 to "Петр",3 to "Лида", 4 to "Петр", 5 to "Анна").
 * Написать функцию, удаляющую элементы по введенному с клавиатуры значению. Т.е.,
 * если набрали «Петр» коллекция должна стать такого вида {1=Иван, 3=Лида, 5=Анна}
 * */
fun main() {
    val people = mutableMapOf(1 to "Иван", 2 to "Петр", 3 to "Лида", 4 to "Петр", 5 to "Анна")
    val new = deleteSlot(people, "Лида")
    println(new)
}

fun deleteSlot(map: MutableMap<Int, String>, slot: String): MutableMap<Int, String> {
    for (i in map.keys) {
        if (map[i] == slot) {
            map.values.remove(slot)   // как мы вообще смогли изменить входной параметр функции -map-
            return map                // раньше это было невозможно
        }
    }
    return map
}