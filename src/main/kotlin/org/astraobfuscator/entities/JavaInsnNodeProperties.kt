package org.astraobfuscator.entities

import kotlinx.serialization.Contextual
import kotlinx.serialization.Serializable
import org.objectweb.asm.tree.FieldInsnNode
import org.objectweb.asm.tree.LdcInsnNode
import org.objectweb.asm.tree.MethodInsnNode

@Serializable
sealed class JavaInsnNodeProperties {
    @Serializable
    data class FieldInsnNodeProperties(
        val owner: String,
        val name: String,
        val descriptor: String
    ) : JavaInsnNodeProperties() {
        companion object {
            fun from(node: FieldInsnNode): FieldInsnNodeProperties {
                return FieldInsnNodeProperties(
                    owner = node.owner,
                    descriptor = node.desc,
                    name = node.name
                )
            }
        }
    }

    @Serializable
    data class LdcInsnNodeProperties(
        @Contextual
        val cst: Any // TODO: serialize Handle, Type and ConstantDynamic
    ) : JavaInsnNodeProperties() {
        companion object {
            fun from(node: LdcInsnNode): LdcInsnNodeProperties {
                return LdcInsnNodeProperties(node.cst)
            }
        }
    }

    @Serializable
    data class MethodInsnNodeProperties(
        val name: String,
        val owner: String,
        val descriptor: String,
    ) : JavaInsnNodeProperties() {
        companion object {
            fun from(node: MethodInsnNode): MethodInsnNodeProperties {
                return MethodInsnNodeProperties(
                    name = node.name,
                    owner = node.owner,
                    descriptor = node.desc
                )
            }
        }
    }
}