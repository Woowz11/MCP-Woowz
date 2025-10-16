package woowz;

import woowz.exception.MCPException;
import woowz.lib.Logger;
import woowz.lib.WL;
import woowz.lib.object.ui.swing.WindowSwing;
import woowz.mcp.Info;
import woowz.mcp.object.BasicBlock;
import woowz.mcp.object.ParsedClassInfo;
import woowz.mcp.object.ParsedMethodInfo;
import woowz.mcp.step.Construction;
import woowz.mcp.step.Filtration;
import woowz.mcp.step.Parsing;
import woowz.mcp.step.Unpack;

import javax.swing.*;
import java.awt.*;
import java.io.File;

public class Run_MCP {
    public static void main(String[] Arg){
        try{
            WL.Install.Start.Logger();

            /*ArgParser ArgP = new ArgParser(Arg);

            String Act = ArgP.Get("Act");

            Logger.Info(Act);*/

            W = new WindowSwing(false).Title("MCP-Woowz").Content(WindowContent()).Show();
        }catch(Exception e){
            Logger.Fatal("Произошла ошибка при запуске Run_MCP!", e);
        }
    }

    private static WindowSwing W;

    private static JPanel WindowContent(){
        try{
            JPanel panel = new JPanel();
            panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

            JTextField filePathField = new JTextField();
            filePathField.setEditable(false);
            filePathField.setColumns(30);

            JButton browseButton = new JButton("Выбрать JAR файл");

            browseButton.addActionListener(e -> {
                FileDialog fd = new FileDialog(W.__Window(), "Выберите JAR файл", FileDialog.LOAD);
                fd.setFile("*.jar");
                fd.setVisible(true);

                String file = fd.getFile();
                String dir  = fd.getDirectory();
                if (file != null) {
                    Info.Jar = new File(dir, file);
                    filePathField.setText(Info.Jar.getAbsolutePath());
                }
            });

            panel.add(filePathField);
            panel.add(browseButton);

            JButton START = new JButton("START");

            START.addActionListener(e -> Start());

            panel.add(START);

            return panel;
        }catch(Exception e){
            throw new MCPException("Произошла ошибка при создании содержимого окна!", e);
        }
    }

    private static void Start(){
        try{
            Filtration.Start(Unpack.Start());

            Parsing.Start();

            Construction.Start();

            for(ParsedClassInfo I : Info.ParsedClasses) {
                for (ParsedMethodInfo MI : I.Methods){
                    for(BasicBlock BB : MI.CFG){
                        Logger.Info(BB);
                    }
                }
            }
        }catch(Exception e){
            Logger.Fatal("Не получилось начать!", e);
        }
    }
}