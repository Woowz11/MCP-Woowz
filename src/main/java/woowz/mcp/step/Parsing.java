package woowz.mcp.step;

import org.objectweb.asm.ClassReader;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.MethodNode;
import woowz.exception.MCPException;
import woowz.lib.Logger;
import woowz.mcp.Info;
import woowz.mcp.object.FileInfo;
import woowz.mcp.object.ParsedClassInfo;
import woowz.mcp.object.ParsedMethodInfo;

import java.lang.reflect.Field;

/**
 * Чтение классов и их парсинг
 */
public class Parsing {
    public static void Start(){
        try{
            Logger.Info("Начало парсинга!");

            Info.ParsedClasses.clear();

            for (FileInfo cls : Info.Classes) {
                ClassReader reader = new ClassReader(cls.Content);
                ClassNode classNode = new ClassNode(Opcodes.ASM9);

                // Вместо обычного ClassVisitor используем ClassNode
                reader.accept(classNode, 0);

                ParsedClassInfo parsedClass = new ParsedClassInfo();
                parsedClass.Name = classNode.name.replace("/", ".");
                parsedClass.Parent = classNode.superName.replace("/", ".");

                // Проходим по методам
                for (MethodNode methodNode : classNode.methods) {
                    ParsedMethodInfo parsedMethod = new ParsedMethodInfo();
                    parsedMethod.Name = methodNode.name;
                    parsedMethod.Descriptor = methodNode.desc;

                    // Сохраняем сам MethodNode для дальнейшего построения CFG
                    parsedMethod.AsmNode = methodNode;

                    // Если нужны opcode-строки сразу, можно собрать их так:
                    methodNode.instructions.forEach(insn -> {
                        int opcode = insn.getOpcode();
                        if (opcode >= 0) parsedMethod.Instructions.add(OpcodesPrinter(opcode));
                    });

                    parsedClass.Methods.add(parsedMethod);
                }

                Info.ParsedClasses.add(parsedClass);
            }

            Logger.Info("Конец парсинга!");
        }catch(Exception e){
            throw new MCPException("Произошла ошибка во время парсинга!", e);
        }
    }

    public static String OpcodesPrinter(int opcode) {
        try {
            for (Field f : Opcodes.class.getFields()) {
                if (f.getType() == int.class && f.getInt(null) == opcode) {
                    return f.getName();
                }
            }
        } catch (IllegalAccessException e) {}
        Logger.Warn("Неизвестный OpCode!\nOpCode: " + opcode);
        return "UNKNOWN_OPCODE_" + opcode;
    }
}
