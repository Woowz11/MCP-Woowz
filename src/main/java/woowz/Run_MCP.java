package woowz;

import woowz.lib.Logger;
import woowz.lib.WL;
import woowz.lib.object.ArgParser;

public class Run_MCP {
    public static void main(String[] Arg){
        try{
            WL.Install.Start.Logger();

            ArgParser ArgP = new ArgParser(Arg);

            Logger.Info(Arg);

            String Act = ArgP.Get("Act");

            Logger.Info(Act);
        }catch(Exception e){
            Logger.Fatal("Произошла ошибка при запуске Run_MCP!", e);
        }
    }
}