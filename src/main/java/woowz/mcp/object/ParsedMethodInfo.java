package woowz.mcp.object;

import org.objectweb.asm.tree.MethodNode;

import java.util.ArrayList;
import java.util.List;

public class ParsedMethodInfo {
    public String Name;
    public String Descriptor;
    public List<String> Instructions = new ArrayList<>();

    public MethodNode AsmNode;
    public List<BasicBlock> CFG;

    @Override public String toString() {
        return "PMI(\"" + Name + "\", \"" + Descriptor + "\", " + Instructions + ")";
    }
}
