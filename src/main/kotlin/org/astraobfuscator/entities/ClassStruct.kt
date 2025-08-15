package org.astraobfuscator.entities

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ClassStruct(
    @SerialName("class_name")
    val className: String,
    @SerialName("source_file_name")
    val sourceFileName: String?,

    val fields: List<JavaField>,
    val methods: List<JavaMethod>,
)

