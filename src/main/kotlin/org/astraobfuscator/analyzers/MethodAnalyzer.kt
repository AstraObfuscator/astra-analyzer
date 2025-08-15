package org.astraobfuscator.analyzers

import org.astraobfuscator.entities.JavaInsnNode
import org.astraobfuscator.entities.JavaInsnNodeProperties
import org.astraobfuscator.entities.JavaMethod
import org.objectweb.asm.tree.*
import org.objectweb.asm.util.Printer
import org.objectweb.asm.util.Textifier
import org.objectweb.asm.util.TraceMethodVisitor
import java.io.PrintWriter
import java.io.StringWriter

object MethodAnalyzer {
    fun analyzeMethod(method: MethodNode): JavaMethod {
        val descriptor = MethodDescriptorAnalyzer.parse(method.desc)
        return JavaMethod(
            access = method.access,
            name = method.name,
            descriptor = descriptor,
            insnNodes = analyzeInsnNodes(method),
            exceptionTable = emptyList(),
            throwExceptions = emptyList(),
            lineNumberMap = emptyMap(),
//            exceptionTable = analyzeExceptionTable(method), // TODO do analyze
//            throwExceptions = analyzeThrowExceptions(method),
//            lineNumberMap = analyzeLineNumberMap(method)
        )
    }

    fun analyzeInsnNodes(method: MethodNode): List<JavaInsnNode> {
        return method.instructions.mapIndexed { index, insn ->
            val textifier = Textifier()
            val tmv = TraceMethodVisitor(textifier)

            insn.accept(tmv)

            val sw = StringWriter()
            textifier.print(PrintWriter(sw))

            val insnOpcode = insn.opcode
            val insnName = Printer.OPCODES[insnOpcode]

            val properties = analyzeInsnNodeProperties(insn)

            JavaInsnNode(index, insnOpcode, insnName, properties)
        }
    }

    fun analyzeInsnNodeProperties(node: AbstractInsnNode): JavaInsnNodeProperties? {
        return when (node) {
            is FieldInsnNode -> JavaInsnNodeProperties.FieldInsnNodeProperties.from(node)
            is MethodInsnNode -> JavaInsnNodeProperties.MethodInsnNodeProperties.from(node)
            is LdcInsnNode -> JavaInsnNodeProperties.LdcInsnNodeProperties.from(node)
            else -> null // not implemented or this node doesn't have properties
        }
    }
}