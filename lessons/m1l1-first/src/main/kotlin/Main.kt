package ru.otus.otuskotlin.marketplace

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    val name = "Kotlin"
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.
    println("Hello, " + name + "!")

    for (i in 1..5) {
        //TIP Press <shortcut actionId="Debug"/> to start debugging your code. We have set one <icon src="AllIcons.Debugger.Db_set_breakpoint"/> breakpoint
        // for you, but you can always add more by pressing <shortcut actionId="ToggleLineBreakpoint"/>.
        println("i = $i")
    }

    var aaa: Any = "111"
    val bbb = if (aaa is String) {
        aaa + "test"
    } else {
        aaa
    }
    println(bbb)

    var nullable = null
    val whatTypeIAm = nullable?.toDouble()
    val guessType = whatTypeIAm ?: 4.5
    val guessType2 = nullable?.toLong() ?: 5
    var anyType: Any = 12
    val castFromAny = anyType as? String
    println(castFromAny)
}