package org.astraobfuscator.utils


class StringCursor(val string: String) {
    private var cursor = 0

    fun move(size: Int): String {
        if (cursor + size > string.length) {
            throw IndexOutOfBoundsException("Cannot move beyond end of string")
        }
        // get data
        val data = string.substring(cursor, cursor + size)
        // move the pointer
        cursor += size
        return data
    }

    fun moveUntil(query: String): String {
        // index the next character
        val data = string.substring(cursor)
        val size = data.indexOf(query) + 1
        return move(size)
    }

    fun moveToEnd(): String {
        return move(string.length - cursor)
    }

    fun peek(size: Int): String {
        if (cursor + size > string.length) return string.substring(cursor)
        return string.substring(cursor, cursor + size)
    }

    fun hasNext(): Boolean {
        return cursor < string.length
    }

    fun currentOffset(): Int = cursor

    override fun toString(): String {
        return "StringCursor(string='$string', cursor=$cursor)"
    }

}

fun String.toCursor() = StringCursor(this)