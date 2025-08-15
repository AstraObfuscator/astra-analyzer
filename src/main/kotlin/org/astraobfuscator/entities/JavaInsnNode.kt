package org.astraobfuscator.entities

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class JavaInsnNode(
    val index: Int,
    // https://en.wikipedia.org/wiki/List_of_Java_bytecode_instructions
    @SerialName("opcode")
    val opCode: Int,
    @SerialName("op_name")
    val opName: String, // for human to read the json

    val properties: JavaInsnNodeProperties? = null
)