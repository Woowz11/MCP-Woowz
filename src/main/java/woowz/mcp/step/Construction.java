package woowz.mcp.step;

import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.JumpInsnNode;
import org.objectweb.asm.tree.LabelNode;
import org.objectweb.asm.tree.MethodNode;
import woowz.exception.MCPException;
import woowz.lib.Logger;
import woowz.mcp.Info;
import woowz.mcp.object.BasicBlock;
import woowz.mcp.object.ParsedClassInfo;
import woowz.mcp.object.ParsedMethodInfo;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Получение зависимостей и т.д у классов и методов
 */
public class Construction {
    public static void Start(){
        try{
            Logger.Info("Начало построения!");

            for(ParsedClassInfo I : Info.ParsedClasses){
                for(ParsedMethodInfo MI : I.Methods){
                    MI.CFG = Build(MI.AsmNode);
                }
            }

            Logger.Info("Конец построения!");
        }catch(Exception e){
            throw new MCPException("Произошла ошибка при построении!", e);
        }
    }

    public static List<BasicBlock> Build(MethodNode method) {
        List<BasicBlock> blocks = new ArrayList<>();
        Map<LabelNode, BasicBlock> labelMap = new HashMap<>();

        if (method.instructions.size() == 0) return blocks;

        BasicBlock currentBlock = new BasicBlock();
        currentBlock.Name = "Block0";
        blocks.add(currentBlock);

        int blockCounter = 1;

        for (AbstractInsnNode insn : method.instructions) {
            if (insn instanceof LabelNode) {
                LabelNode label = (LabelNode) insn;
                if (!currentBlock.Instructions.isEmpty()) {
                    currentBlock = new BasicBlock();
                    currentBlock.Name = "Block" + blockCounter++;
                    blocks.add(currentBlock);
                }
                labelMap.put(label, currentBlock);
            }
            currentBlock.Instructions.add(insn);
        }

        // Построение связей
        for (int i = 0; i < blocks.size(); i++) {
            BasicBlock block = blocks.get(i);
            if (block.Instructions.isEmpty()) continue;

            AbstractInsnNode lastInsn = block.Instructions.get(block.Instructions.size() - 1);
            int opcode = lastInsn.getOpcode();

            if (lastInsn instanceof JumpInsnNode jumpNode) {
                block.Successors.add(labelMap.get(jumpNode.label));
                if (opcode >= 153 && opcode <= 166) { // условные переходы IF_*
                    // условный переход: следующий блок тоже может выполняться
                    if (i + 1 < blocks.size()) block.Successors.add(blocks.get(i + 1));
                }
            } else if (opcode >= 172 && opcode <= 177) {
                // RETURN — нет successors
            } else {
                if (i + 1 < blocks.size()) block.Successors.add(blocks.get(i + 1));
            }
        }

        return blocks;
    }
}
