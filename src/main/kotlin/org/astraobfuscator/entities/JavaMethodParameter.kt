package org.astraobfuscator.entities

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class JavaMethodParameter(
    @SerialName("java_type")
    val javaType: JavaType,
    @SerialName("is_varargs")
    val isVarargs: Boolean

)