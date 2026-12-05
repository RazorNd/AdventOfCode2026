package ru.razornd.aoc.day05

sealed interface Button {

    fun applyTo(value: Int): Int

    data class AppendDigit(val digit: Int) : Button {
        override fun applyTo(value: Int) = value * 10 + digit
    }

    data class Multiply(val factor: Int) : Button {
        override fun applyTo(value: Int) = value * factor
    }

    data class Divide(val divisor: Int) : Button {
        override fun applyTo(value: Int) = value / divisor
    }

    data class Replace(val replacement: Int, val newValue: Int) : Button {
        override fun applyTo(value: Int) = value.toString().replace(replacement.toString(), newValue.toString()).toInt()
    }

    object Octal : Button {
        override fun applyTo(value: Int) = value.toString(8).toInt()
    }

    object Backspace : Button {
        override fun applyTo(value: Int) = value / 10
    }


    companion object Parser {

        fun parse(input: String): List<Button> = input.split(" ").map { it.trim('[', ']').toButton() }

        private fun String.toButton() = when {
            startsWith('*') -> Multiply(substring(1).toInt())
            startsWith('/') -> Divide(substring(1).toInt())
            contains("->") -> split("->").let { (replacement, newValue) ->
                Replace(replacement.toInt(), newValue.toInt())
            }

            equals("oct") -> Octal
            equals("bksp") -> Backspace
            else -> AppendDigit(toInt())
        }
    }
}
