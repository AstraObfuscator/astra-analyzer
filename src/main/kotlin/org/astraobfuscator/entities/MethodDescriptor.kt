package org.astraobfuscator.entities

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class MethodDescriptor(
    @SerialName("parameter_types")
    val parameterTypes: List<JavaType>,
    @SerialName("return_type")
    val returnType: JavaType
)