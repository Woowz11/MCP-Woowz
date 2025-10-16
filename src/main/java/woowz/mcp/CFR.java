package woowz.mcp;

import woowz.exception.MCPException;
import woowz.lib.Logger;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class CFR {
    /**
     * Декомпилирует JAR в Java исходники с помощью CFR
     * @param jarFile JAR файл для декомпиляции
     * @param outputDir Папка для исходников
     */
    public static void JarToJavaCFR(File jarFile, File outputDir) {
        if (!jarFile.exists()) throw new MCPException("JAR не найден!");
        if (!outputDir.exists()) outputDir.mkdirs();

        Logger.Info("Начало декомпиляции JAR через CFR: " + jarFile.getName());
        try {
            List<String> args = new ArrayList<>();
            args.add(jarFile.getAbsolutePath());      // входной JAR
            args.add("--outputdir");
            args.add(outputDir.getAbsolutePath());    // выходная папка
            args.add("--silent");
            args.add("true");                          // отключаем спам
            args.add("--comments");
            args.add("true");                          // вставляем комментарии

            // Вызываем CFR
            org.benf.cfr.reader.Main.main(args.toArray(new String[0]));

            Logger.Info("Декомпиляция завершена. Исходники в: " + outputDir.getAbsolutePath());
        } catch (Exception e) {
            throw new MCPException("Ошибка при декомпиляции через CFR!", e);
        }
    }

}
