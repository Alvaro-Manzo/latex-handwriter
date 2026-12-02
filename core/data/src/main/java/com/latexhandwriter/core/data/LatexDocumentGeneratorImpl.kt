package com.latexhandwriter.core.data

import com.latexhandwriter.core.domain.LatexDocumentGenerator
import com.latexhandwriter.core.domain.model.RecognizedText

class LatexDocumentGeneratorImpl : LatexDocumentGenerator {

    override fun generate(recognized: RecognizedText): String {
        val source = recognized.rawText
            .replace(Regex("[\\p{Cc}]"), "")
            .replace(Regex("[\\p{Zs}]"), " ")
            .trim()
        if (source.isEmpty()) {
            return "\\section*{Nota}\\n\\subsection*{Sin texto reconocido}\\n"
        }
        val blocks = source.split(Regex("\\n\\s*\\n")).map { it.trim() }.filter { it.isNotEmpty() }
        val parts = blocks.map { block ->
            if (isMathBlock(block)) "\\[${toMathExpression(block)}]" else escapeText(block)
        }
        val body = parts
            .let { if (isMathBlock(blocks.first())) it else it.drop(1) }
            .joinToString(separator = "\n\n")
        val header = if (isMathBlock(blocks.first())) "" else "\\section*{${escapeText(firstLine(blocks[0]))}}\n\n"
        return header + body + "\n"
    }

    private fun firstLine(block: String): String = block.lineSequence().firstOrNull()?.trim().orEmpty()

    private fun isMathBlock(block: String): Boolean = MATH_OPERATOR.containsMatchIn(block)

    private fun toMathExpression(raw: String): String {
        var expression = raw.trim()
            .replace("×", "\\times")
            .replace("÷", "\\div")
            .replace("·", "\\cdot")
            .replace("π", "\\pi")
            .replace("√", "\\sqrt")
        expression = FRACTION_REGEX.replace(expression) { match ->
            val numerator = match.groupValues[1]
            val denominator = match.groupValues[2]
            "\\frac{$numerator}{$denominator}"
        }
        return expression.map { GREEK_SYMBOLS[it] ?: it.toString() }.joinToString("")
    }

    private val MATH_OPERATOR = Regex("[=^_*/+\\-×÷<>]")

    private val FRACTION_REGEX = Regex("([A-Za-z0-9]+)\\s*/\\s*([A-Za-z0-9]+)")

    private val GREEK_SYMBOLS: Map<Char, String> = mapOf(
        'α' to "\\alpha",
        'β' to "\\beta",
        'γ' to "\\gamma",
        'δ' to "\\delta",
        'ε' to "\\epsilon",
        'ζ' to "\\zeta",
        'η' to "\\eta",
        'θ' to "\\theta",
        'λ' to "\\lambda",
        'μ' to "\\mu",
        'π' to "\\pi",
        'ρ' to "\\rho",
        'σ' to "\\sigma",
        'τ' to "\\tau",
        'φ' to "\\phi",
        'χ' to "\\chi",
        'ψ' to "\\psi",
        'ω' to "\\omega",
        'Γ' to "\\Gamma",
        'Δ' to "\\Delta",
        'Θ' to "\\Theta",
        'Λ' to "\\Lambda",
        'Ω' to "\\Omega",
        'Σ' to "\\Sigma",
        '∩' to "\\cap",
        '∪' to "\\cup",
    )

    private fun escapeText(value: String): String = buildString {
        for (char in value) {
            when (char) {
                '\\' -> append("\\textbackslash{}")
                '&' -> append("\\&")
                '%' -> append("\\%")
                '$' -> append("\\$")
                '#' -> append("\\#")
                '_' -> append("\\_")
                '{' -> append("\\{")
                '}' -> append("\\}")
                '~' -> append("\\~{}")
                '^' -> append("\\^{}")
                else -> append(char)
            }
        }
    }
}
