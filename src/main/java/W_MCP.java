import woowz.lib.Logger;
import woowz.lib.WL;

public class W_MCP {
    public static void main(String[] Arg){

        System.out.println("system out");

        Logger.Info("Hi!!!!");
        Logger.Info("1\n2\n3\n4\n5\n6\n7\n");

        WL.Install.Start.Logger();

        System.out.println("system out");

        Logger.Info("OMG");
        Logger.Info("1\n2\n3\n4\n5\n6\n7\n");

        Logger.Warn("warn");
        Logger.Error("error");
        Logger.Fatal("fatal");
        Logger.Debug("debug");

        WL.Install.Stop.Logger();

        System.out.println("system out");

        Logger.Info("omg((((");
    }
}