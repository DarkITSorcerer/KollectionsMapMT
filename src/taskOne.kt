/** 1.	*** Напишите функцию, которая получает на вход массив элементов типа К (Generic)
 * и возвращает Map<K, Int>, где K — значение из массива, а Int — количество вхождений в массив.
 * Т.е. массив val array = arrayOf(2, 4, 7, 1, 2, 4). Выходные данные: {1=1, 2=2, 4=2, 7=1}.
 * */
fun main() {
    val array = arrayOf('a','b','a','c','a','b')
println(array.getTransformToMap())
}

fun <T> Array<T>.getTransformToMap(): MutableMap<T, Int> {
    var arrayMap = mutableMapOf<T, Int>()
    for (i in this) {
        arrayMap.put(i, arrayMap.getOrDefault(i, 0) + 1)
    }
    return arrayMap
}