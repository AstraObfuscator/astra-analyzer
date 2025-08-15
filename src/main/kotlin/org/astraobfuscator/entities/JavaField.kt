package org.astraobfuscator.entities

import kotlinx.serialization.Serializable


@Serializable
data class JavaField(
    val access: Int, // same as asm access mask
    val name: String,
)