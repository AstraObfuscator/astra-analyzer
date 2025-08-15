package org.astraobfuscator.entities

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class JavaType(
    @SerialName("name")
    val name: String,
    @SerialName("is_primitive_type")
    val isPrimitiveType: Boolean,
    @SerialName("is_array")
    val isArray: Boolean,
)