package woowz.mcp.step;

import soot.*;
import soot.jimple.Stmt;
import soot.options.Options;
import woowz.exception.MCPException;
import woowz.lib.Logger;
import woowz.mcp.object.IRClassInfo;
import woowz.mcp.object.IRMethodInfo;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class Stupid {
    public static List<IRClassInfo> Start(File jarFile) {
        if (jarFile == null || !jarFile.exists()) {
            throw new MCPException("JAR файл не выбран или не существует!");
        }

        Logger.Info("Начало конвертации JAR в IR: " + jarFile.getAbsolutePath());

        try {
            List<IRClassInfo> classesIR = new ArrayList<>();

            // 🧠 Определяем путь к Java runtime
            String javaHome = System.getProperty("java.home");
            File jmods = new File(javaHome, "lib/modules");
            File rtJar = new File(javaHome, "../lib/rt.jar");

            String classpath;
            if (jmods.exists()) {
                classpath = jarFile.getAbsolutePath() + File.pathSeparator + javaHome;
            } else if (rtJar.exists()) {
                classpath = jarFile.getAbsolutePath() + File.pathSeparator + rtJar.getAbsolutePath();
            } else {
                throw new MCPException("Не удалось найти JDK библиотеки! Убедись, что JAVA_HOME установлен.");
            }

            // ⚙️ Настройки Soot
            Options.v().set_soot_classpath(classpath);
            Options.v().set_process_dir(List.of(jarFile.getAbsolutePath()));
            Options.v().set_output_format(Options.output_format_jimple);
            Options.v().set_allow_phantom_refs(true);
            Options.v().set_prepend_classpath(true);
            Options.v().set_whole_program(true);
            Options.v().set_keep_line_number(true);

            Scene.v().loadNecessaryClasses();

            // 🔄 Обход классов
            for (SootClass sc : Scene.v().getApplicationClasses()) {
                IRClassInfo clsIR = new IRClassInfo();
                clsIR.Name = sc.getName();

                for (SootMethod method : sc.getMethods()) {
                    if (!method.isConcrete()) continue;

                    IRMethodInfo miIR = new IRMethodInfo();
                    miIR.Name = method.getName();

                    Body body = method.retrieveActiveBody();
                    for (Unit u : body.getUnits()) {
                        Stmt stmt = (Stmt) u;
                        miIR.IR.add(stmt);
                    }

                    clsIR.Methods.add(miIR);
                }

                classesIR.add(clsIR);
            }

            Logger.Info("Конвертация JAR в IR завершена!");
            return classesIR;

        } catch (Exception e) {
            throw new MCPException("Ошибка при конвертации JAR в IR!", e);
        }
    }
}
