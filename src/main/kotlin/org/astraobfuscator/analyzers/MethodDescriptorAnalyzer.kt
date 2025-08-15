package org.astraobfuscator.analyzers

import org.astraobfuscator.entities.JavaType
import org.astraobfuscator.entities.MethodDescriptor
import org.astraobfuscator.utils.StringCursor
import org.astraobfuscator.utils.toCursor


object MethodDescriptorAnalyzer {
    private val baseTypeMap = mapOf(
        "B" to "byte",
        "C" to "char",
        "D" to "double",
        "F" to "float",
        "I" to "int",
        "J" to "long",
        "S" to "short",
        "Z" to "boolean",
        "V" to "void",
    )

    fun parse(descriptor: String): MethodDescriptor {
        val cursor = descriptor.toCursor()
        cursor.move(1) // (
        val paramTypeCursor = cursor.moveUntil(")").removeSuffix(")").toCursor()

        val types = if (paramTypeCursor.hasNext()) {
            val descriptors = generateSequence {
                paramTypeCursor.parseNextDescriptor()
            }

            descriptors.map {
                convertType(it)
            }.toList()
        } else {
            emptyList()
        }

        // parse return type
        val returnType = convertType(cursor.moveToEnd())
        return MethodDescriptor(types, returnType)
    }

    private fun convertType(rawType: String, isArray: Boolean = false): JavaType {
        val type = rawType.removeSuffix(";")

        if (type.startsWith("[")) {
            // parse array
            return convertType(type.substring(1), isArray = true)
        }

        if (!type.startsWith("L")) {
            // try to find in the baseType map
            return JavaType(baseTypeMap[type]!!, true, isArray)
        }
        // parse custom type
        val typeClass = type.removePrefix("L")
        return JavaType(typeClass, false, isArray)
    }

    private fun StringCursor.parseNextDescriptor(): String? {
        val start = currentOffset()
        val ch = peek(1).firstOrNull() ?: return null

        return when (ch) {
            'B', 'C', 'D', 'F', 'I', 'J', 'S', 'Z', 'V' -> {
                move(1) // primitive type
            }

            '[' -> {
                move(1)
                parseNextDescriptor() // recursively parse the element type
                string.substring(start, currentOffset())
            }

            'L' -> {
                move(1)
                val semi = string.indexOf(';', currentOffset())
                if (semi == -1) throw Exception("Unterminated class descriptor")
                val size = semi - currentOffset() + 1
                move(size)
                string.substring(start, currentOffset())
            }

            else -> throw Exception("Unknown descriptor prefix: '$ch'")
        }
    }
}

