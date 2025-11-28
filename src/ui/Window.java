package ui;

import java.awt.Dimension;

import javax.swing.JFrame;

import core.App;

public class Window extends JFrame {
    public static int screenWidth, screenHeight;
    public static float screenSizeUnit;

    public Window(MainPanel root) {
        Window.screenWidth = 640;
        Window.screenHeight = 480;
        Window.screenSizeUnit = 16;

        this.setTitle(App.DEFAULT_APP_TITLE);
        this.setResizable(false);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setSize(new Dimension(Window.screenWidth, Window.screenHeight));

        this.add(root);

        this.setVisible(true);
    }

}