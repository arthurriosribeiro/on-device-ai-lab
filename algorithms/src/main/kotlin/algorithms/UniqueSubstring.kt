package algorithms

import model.UniqueSubstringDTO
import readString


object UniqueSubstring {
    internal fun startUniqueSubstring() {
        println("=====================================================================================================")
        println(
            "Welcome to Unique Substring! On this algorithm we will find the longest contiguous substring that contains" +
                    "no duplicate characters."
        )
        println("=====================================================================================================")

        val string = readString("Provide a text: ")
        val uniqueSubstring = getUniqueSubstring(string)

        printResult(uniqueSubstring)
    }

    internal fun getUniqueSubstring(input: String): UniqueSubstringDTO {
        var leftIndex = 0
        var bestSubstring = ""
        var currentSubstring = ""
        var bestIndices = 0..0

        if (input.toSet().size == 1) {
            bestSubstring = input.substring(0..0)
            return UniqueSubstringDTO(bestSubstring, input, 1, bestIndices)
        }

        for (rightIndex in input.indices) {
            while (currentSubstring.contains(input[rightIndex])) {
                currentSubstring = currentSubstring.drop(1)
                leftIndex++
            }

            currentSubstring += input[rightIndex]

            if (bestSubstring.isEmpty() || bestSubstring.length < currentSubstring.length) {
                bestSubstring = currentSubstring
                bestIndices = leftIndex..rightIndex
            }
        }

        return UniqueSubstringDTO(bestSubstring, input, bestSubstring.length, bestIndices)
    }

    private fun printResult(uniqueSubstring: UniqueSubstringDTO) {
        val string = buildString {
            append("\nFor the input ${CLIModifier.bold}${uniqueSubstring.input}${CLIModifier.default} we find the longest contiguous substring ")
            append(CLIModifier.bold)
            append(uniqueSubstring.substring)
            append(CLIModifier.default)
            append(" using ${CLIModifier.bold}${uniqueSubstring.length}${CLIModifier.default} indices, ")
            append("from ${CLIModifier.bold}${uniqueSubstring.indices.first}${CLIModifier.default} ")
            append("to ${CLIModifier.bold}${uniqueSubstring.indices.last}${CLIModifier.default}")
        }

        println(string)
    }
}