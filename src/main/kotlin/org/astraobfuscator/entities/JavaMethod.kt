package org.astraobfuscator.entities

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class JavaMethod(
    val access: Int, // same as asm access mask
    val name: String,
    val descriptor: MethodDescriptor,
    @SerialName("insn_nodes")
    val insnNodes: List<JavaInsnNode>,
    @SerialName("exception_table")
    val exceptionTable: List<ExceptionRegion>,
    @SerialName("throw_exceptions")
    val throwExceptions: List<String>,

    @SerialName("line_number_map")
    val lineNumberMap: Map<Int, Int>, // line num -> index
)