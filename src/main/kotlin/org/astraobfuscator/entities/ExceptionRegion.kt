package org.astraobfuscator.entities

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ExceptionRegion(
    @SerialName("from_index")
    val fromIndex: Int,
    @SerialName("to_index")
    val toIndex: Int,
    @SerialName("jump_target_index")
    val jumpTargetIndex: Int
)