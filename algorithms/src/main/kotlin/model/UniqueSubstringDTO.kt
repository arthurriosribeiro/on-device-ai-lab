package model

data class UniqueSubstringDTO(
    val substring: String,
    val input: String,
    val length: Int,
    val indices: IntRange
) {
    init {
        require(input.isEmpty()) { "Input must be non-empty." }
        require(length in 1..input.length) { "Length must be between 1 and ${input.length}." }
        require(indices.last - indices.first == length
                && indices.first in input.indices
                && indices.last in input.indices) { "Indices must match the length and it must be within indices input." }
        require(substring == input.substring(indices)
                && substring.length == input.toSet().size) { "Substring must match the indices input substring letters."}
    }
}
