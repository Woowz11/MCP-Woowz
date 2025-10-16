package woowz.mcp.step;

import woowz.exception.MCPException;
import woowz.lib.Logger;
import woowz.mcp.Info;
import woowz.mcp.object.FileInfo;
import woowz.mcp.object.JarEntryInfo;

import java.util.List;

/**
 * Разделение файлов по типам
 */
public class Filtration {
    public static void Start(List<JarEntryInfo> Files){
        try{
            Logger.Info("Начало фильтрации!");

            Info.Classes.clear(); Info.Resources.clear(); Info.Manifest.clear();

            for(JarEntryInfo JEI : Files){
                if(JEI.IsDirectory){ continue; }

                String Name = JEI.Name;

                FileInfo FI = new FileInfo(Name, JEI.Content);

                if(Name.endsWith(".class")){
                    Info.Classes.add(FI);
                }else if(Name.equalsIgnoreCase("META-INF/MANIFEST.MF")){
                    Info.Manifest.add(FI);
                }else{
                    Info.Resources.add(FI);
                }
            }

            Logger.Info("Конец фильтрации!");
        }catch(Exception e){
            throw new MCPException("Произошла ошибка при фильтрации!", e);
        }
    }
}
