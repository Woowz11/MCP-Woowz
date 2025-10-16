package woowz;

import woowz.exception.MCPException;
import woowz.lib.Logger;
import woowz.lib.WL;
import woowz.lib.object.ui.swing.WindowSwing;

import javax.swing.*;
import java.awt.*;

public class Run_MCP {
    public static void main(String[] Arg){
        try{
            WL.Install.Start.Logger();

            /*ArgParser ArgP = new ArgParser(Arg);

            String Act = ArgP.Get("Act");

            Logger.Info(Act);*/

            WindowSwing W = new WindowSwing(false).Title("MCP-Woowz").Content(WindowContent()).Show();
        }catch(Exception e){
            Logger.Fatal("Произошла ошибка при запуске Run_MCP!", e);
        }
    }

    private static JPanel WindowContent(){
        try{
            JPanel mainPanel = new JPanel();
            mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
            mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

            // ==================== Выбор JAR файла ====================
            JPanel jarPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
            JLabel jarLabel = new JLabel("Выбранный файл: ");
            JTextField jarField = new JTextField(25);
            jarField.setEditable(false);
            JButton browseButton = new JButton("Обзор…");

            browseButton.addActionListener(e -> {
                JFileChooser chooser = new JFileChooser();
                chooser.setFileSelectionMode(JFileChooser.FILES_ONLY);
                chooser.setDialogTitle("Выберите .jar файл");
                int result = chooser.showOpenDialog(mainPanel);
                if (result == JFileChooser.APPROVE_OPTION) {
                    jarField.setText(chooser.getSelectedFile().getAbsolutePath());
                }
            });

            jarPanel.add(jarLabel);
            jarPanel.add(jarField);
            jarPanel.add(browseButton);

            mainPanel.add(jarPanel);
            mainPanel.add(Box.createVerticalStrut(20)); // Отступ

            // ==================== Кнопки действий ====================
            JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
            JButton decompileButton = new JButton("Decompile");
            JButton recompileButton = new JButton("Recompile");
            JButton runButton = new JButton("Run MCP");

            // Пример обработчиков кнопок
            decompileButton.addActionListener(e -> {
                String jarPath = jarField.getText();
                if (jarPath.isEmpty()) {
                    Logger.Warn("Сначала выберите JAR файл!");
                } else {
                    Logger.Info("Запуск декомпиляции для: " + jarPath);
                    // Здесь вызывается твой метод декомпиляции
                }
            });

            recompileButton.addActionListener(e -> {
                String jarPath = jarField.getText();
                if (jarPath.isEmpty()) {
                    Logger.Warn("Сначала выберите JAR файл!");
                } else {
                    Logger.Info("Запуск перекомпиляции для: " + jarPath);
                }
            });

            runButton.addActionListener(e -> {
                Logger.Info("Запуск MCP!");
            });

            actionPanel.add(decompileButton);
            actionPanel.add(recompileButton);
            actionPanel.add(runButton);

            mainPanel.add(actionPanel);

            return mainPanel;
        }catch(Exception e){
            throw new MCPException("Произошла ошибка при создании содержимого окна!", e);
        }
    }
}