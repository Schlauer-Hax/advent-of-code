interface Solution {
    val firstPart: (String) -> Any?
    val secondPart: (String) -> Any?
}

fun Solution.run(input: String): List<Any?> = input.replace("\r", "").let { listOf(firstPart(it), secondPart(it)) }
