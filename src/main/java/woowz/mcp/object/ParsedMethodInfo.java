package woowz.mcp.object;

import java.util.ArrayList;
import java.util.List;

public class ParsedMethodInfo {
    public String Name;
    public String Descriptor;
    public List<String> Instructions = new ArrayList<>();

    @Override public String toString() {
        return "PMI(\"" + Name + "\", \"" + Descriptor + "\", " + Instructions + ")";
    }
}
