package woowz.mcp.step;

import woowz.exception.MCPException;
import woowz.lib.Logger;
import woowz.mcp.Info;
import woowz.mcp.object.JarEntryInfo;

import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;

/**
 * Чтение файлов из jar файла
 */
public class Unpack {
    public static List<JarEntryInfo> Start(){
        if (Info.Jar == null || !Info.Jar.exists()) {
            throw new MCPException("JAR файл не выбран или не существует!");
        }

        Logger.Info("Начало распаковки!\nФайл: " + Info.Jar.getAbsolutePath());

        List<JarEntryInfo> Result = new ArrayList<>();

        try (JarFile jarFile = new JarFile(Info.Jar)) {
            Enumeration<JarEntry> entries = jarFile.entries();
            while (entries.hasMoreElements()) {
                JarEntry E = entries.nextElement();

                JarEntryInfo I = new JarEntryInfo();
                I.Name = E.getName();
                I.IsDirectory = E.isDirectory();

                if(!I.IsDirectory){ I.Content = jarFile.getInputStream(E).readAllBytes(); }

                Result.add(I);
            }
        } catch (Exception e) {
            throw new MCPException("Ошибка при чтении JAR файла!", e);
        }

        Logger.Info("Конец распаковки!");

        return Result;
    }
}
