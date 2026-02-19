fun main() {
    val string=readln()
    if (isPalindrom3(string)) {
        println("palindrom")
    }else{
        println("not palindrom")
    }
}
fun isPalindrom(str: String): Boolean {
    var i = 0
    while (i < str.length/2) {
        if (str[i]!= str[str.length-1-i]){
            return false
        }
        i++
    }
    return true
}

fun isPalindrom2(str: String) = str == str.reversed()

fun isPalindrom3(str: String): Boolean{
    val strModified = str.lowercase().filter { char -> char.isLetterOrDigit() }
    return strModified == strModified.reversed()
}
