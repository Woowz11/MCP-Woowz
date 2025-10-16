package woowz.mcp.object;

public class JarEntryInfo {
    public String Name;
    public boolean IsDirectory;
    public byte[] Content;

    @Override public String toString() {
        return "JEI(\"" + Name + "\", " + IsDirectory + ")";
    }
}
