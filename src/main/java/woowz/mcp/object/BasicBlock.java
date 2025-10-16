package woowz.mcp.object;

import org.objectweb.asm.tree.AbstractInsnNode;

import java.util.ArrayList;
import java.util.List;

public class BasicBlock {
    public String Name;
    public List<AbstractInsnNode> Instructions = new ArrayList<>();
    public List<BasicBlock> Successors = new ArrayList<>();

    @Override public String toString() {
        return "BB(\"" + Name + "\", " + Instructions.stream()
                .map(n -> "opcode=" + n.getOpcode() + ",type=" + n.getType())
                .reduce((a, b) -> a + ";" + b).orElse("") + ")";
    }
}
