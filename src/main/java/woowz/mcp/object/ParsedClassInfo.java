package woowz.mcp.object;

import java.util.ArrayList;
import java.util.List;

public class ParsedClassInfo {
    public String Name;
    public String Parent;
    public List<ParsedMethodInfo> Methods = new ArrayList<>();

    @Override public String toString() {
        return "PCI(\"" + Name + "\", \"" + Parent + "\", " + Methods + ")";
    }
}
