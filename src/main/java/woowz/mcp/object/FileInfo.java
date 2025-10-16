package woowz.mcp.object;

public class FileInfo {
    public String Name;
    public byte[] Content;

    public FileInfo(String Name, byte[] Content){ this.Name = Name; this.Content = Content; }

    @Override
    public String toString() {
        return "FI(\"" + Name + "\", " + Content.length + ")";
    }
}
