import org.astraobfuscator.analyzers.MethodAnalyzer
import org.astraobfuscator.entities.*
import org.objectweb.asm.Opcodes.*
import org.objectweb.asm.tree.*
import kotlin.test.Test
import kotlin.test.assertEquals


class MethodAnalyzerTests {
    private fun createMockMethod(): MethodNode {
        val cn = ClassNode(ASM9)
        cn.version = V17
        cn.access = ACC_PUBLIC
        cn.name = "Example"
        cn.superName = "java/lang/Object"

        val foo = MethodNode(
            ACC_PUBLIC or ACC_STATIC,
            "foo",
            "()V",
            null,
            null
        )

        val il = foo.instructions


        // System.out
        il.add(
            FieldInsnNode(
                GETSTATIC,
                "java/lang/System",
                "out",
                "Ljava/io/PrintStream;"
            )
        )


        // constant "helloworld"
        il.add(LdcInsnNode("helloworld"))

        // PrintStream.println(String)
        il.add(
            MethodInsnNode(
                INVOKEVIRTUAL,
                "java/io/PrintStream",
                "println",
                "(Ljava/lang/String;)V",
                false
            )
        )


        // return
        il.add(InsnNode(RETURN))

        return foo
    }

    @Test
    fun `test analyze method`() {
        val mockMethod = createMockMethod()

        val method: JavaMethod = MethodAnalyzer.analyzeMethod(mockMethod)
        println(method)

        val expectedMethod = JavaMethod(
            access = ACC_PUBLIC,
            name = "foo",
            descriptor = MethodDescriptor(
                parameterTypes = emptyList(),
                returnType = JavaType(name = "void", isPrimitiveType = true, isArray = false)
            ),
            insnNodes = listOf(
                JavaInsnNode(
                    index = 0,
                    opCode = GETSTATIC,
                    opName = "GETSTATIC",
                    properties = JavaInsnNodeProperties.FieldInsnNodeProperties(
                        owner = "java/lang/System",
                        name = "out",
                        descriptor = "Ljava/io/PrintStream;"
                    )
                )
            ),
            exceptionTable = emptyList(),
            throwExceptions = emptyList(),
            lineNumberMap = emptyMap()
        )

        assertEquals(expectedMethod, method)
    }
}