package woowz.mcp;

import woowz.mcp.object.FileInfo;
import woowz.mcp.object.ParsedClassInfo;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class Info {
    public static File Jar;

    public static final List<FileInfo> Classes   = new ArrayList<>();
    public static final List<FileInfo> Resources = new ArrayList<>();
    public static final List<FileInfo> Manifest  = new ArrayList<>();

    public static final List<ParsedClassInfo> ParsedClasses = new ArrayList<>();

    //public static final List<ConstructedClass> ConstructedClasses = new ArrayList<>();
}
