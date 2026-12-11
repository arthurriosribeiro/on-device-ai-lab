package model

data class UniqueSubstringDTO(
    val substring: String,
    val input: String,
    val length: Int,
    val indices: IntRange
) {
    init {
        require(input.isNotEmpty()) { "Input must be non-empty." }
        require(length in 1..input.length) { "Length must be between 1 and ${input.length}." }
        require((substring.length == length)
                && indices.first in input.indices
                && indices.last in input.indices) { "Indices must match the length and it must be within indices input." }
        require(substring == input.substring(indices)) { "Substring must match the indices input substring letters."}
    }
}
