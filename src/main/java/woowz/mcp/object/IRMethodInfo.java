package woowz.mcp.object;

import soot.jimple.Stmt;

import java.util.ArrayList;
import java.util.List;

public class IRMethodInfo {
    public String Name;
    public List<Stmt> IR = new ArrayList<>();
}
