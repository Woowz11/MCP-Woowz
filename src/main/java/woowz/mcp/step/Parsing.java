package woowz.mcp.step;

import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.Opcodes;
import woowz.exception.MCPException;
import woowz.lib.Logger;
import woowz.mcp.Info;
import woowz.mcp.object.FileInfo;
import woowz.mcp.object.ParsedClassInfo;
import woowz.mcp.object.ParsedMethodInfo;

import java.lang.reflect.Field;

public class Parsing {
    public static void Start(){
        try{
            Logger.Info("Начало парсинга!");

            Info.ParsedClasses.clear();

            for (FileInfo cls : Info.Classes) {
                ClassReader reader = new ClassReader(cls.Content);

                reader.accept(new ClassVisitor(Opcodes.ASM9) {
                    ParsedClassInfo I = new ParsedClassInfo();

                    @Override public void visit(int version, int access, String name, String signature, String superName, String[] interfaces) {
                       I.Name   = name.replace("/", ".");
                       I.Parent = superName.replace("/", ".");
                    }

                    @Override public MethodVisitor visitMethod(int access, String name, String descriptor, String signature, String[] exceptions) {
                        ParsedMethodInfo MI = new ParsedMethodInfo();
                        MI.Name = name;
                        MI.Descriptor = descriptor;
                        I.Methods.add(MI);

                        return new MethodVisitor(Opcodes.ASM9) {
                            @Override public void visitInsn(int opcode) {
                                MI.Instructions.add(OpcodesPrinter(opcode));
                            }
                        };
                    }

                    @Override public void visitEnd(){
                        Info.ParsedClasses.add(I);
                    }

                }, 0);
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
