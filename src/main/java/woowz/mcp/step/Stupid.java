package woowz.mcp.step;

import soot.G;
import soot.PackManager;
import soot.Scene;
import soot.SootClass;
import soot.options.Options;
import woowz.exception.MCPException;
import woowz.lib.Logger;

import java.io.File;
import java.util.List;

/**
 * Полная конвертация JAR → Java Source
 */
public class Stupid {

    /**
     * Конвертирует JAR в Java код напрямую
     */
    public static void JarToJava(File jarFile, File outputDir) {
        if (!jarFile.exists()) throw new MCPException("JAR не найден!");
        if (!outputDir.exists()) outputDir.mkdirs();

        Logger.Info("Начало конвертации JAR → Java: " + jarFile.getName());
        try {
            // Полный сброс Soot
            G.reset();

            // Путь к JDK
            String javaHome = System.getProperty("java.home");
            File jmods = new File(javaHome, "lib/modules");
            String basePath;
            if (jmods.exists()) {
                basePath = javaHome;
            } else {
                File rtJar = new File(javaHome, "../lib/rt.jar");
                if (!rtJar.exists()) throw new MCPException("Не удалось найти JDK библиотеки!");
                basePath = rtJar.getAbsolutePath();
            }

            // Настройка Soot
            String sootCP = jarFile.getAbsolutePath() + File.pathSeparator + basePath;
            Options.v().set_soot_classpath(sootCP);
            Options.v().set_process_dir(List.of(jarFile.getAbsolutePath()));
            Options.v().set_output_format(Options.output_format_dava);
            Options.v().set_output_dir(outputDir.getAbsolutePath());
            Options.v().set_allow_phantom_refs(true);
            Options.v().set_prepend_classpath(true);
            Options.v().set_whole_program(true);
            Options.v().set_verbose(false);
            Options.v().set_keep_line_number(true);

            // Загружаем классы
            Scene.v().loadNecessaryClasses();

            int count = 0;
            for (SootClass sc : Scene.v().getApplicationClasses()) {
                sc.setApplicationClass();
                count++;
            }
            Logger.Info("Найдено классов: " + count);

            // Запуск Dava для генерации Java
            Logger.Info("Запуск Dava...");
            PackManager.v().runPacks();
            PackManager.v().writeOutput();

            Logger.Info("Конвертация завершена. Выход: " + outputDir.getAbsolutePath());

        } catch (Exception e) {
            Logger.Error("Ошибка генерации Java через Dava!", e);
            throw new MCPException("Ошибка генерации Java через Dava!", e);
        }
    }
}
