package ui;

import java.awt.Color;
import java.awt.Graphics;

import javax.swing.JPanel;

import core.App;
import core.gamestate.State;
import input.keyboard.KeyInputs;
import input.mouse.MouseInputs;

public class MainPanel extends JPanel {
    MouseInputs mouseInputs;
    KeyInputs keyInputs;

    public MainPanel() {
        this.setBackground(Color.black);
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (App.getCurrState() != null)
            App.getCurrState().render(g);
    }

    public void updateMouseInputs() {
        State newState = App.getCurrState();

        this.removeMouseListener(mouseInputs);
        this.removeMouseMotionListener(mouseInputs);

        if (newState == null || newState.getMouseInputs() == null)
            return;

        mouseInputs = newState.getMouseInputs();

        this.addMouseListener(mouseInputs);
        this.addMouseMotionListener(mouseInputs);
    }

    public void updateKeyInputs() {
        State newState = App.getCurrState();

        this.removeKeyListener(keyInputs);

        if (newState == null || newState.getKeyInputs() == null)
            return;

        keyInputs = newState.getKeyInputs();

        this.addKeyListener(keyInputs);
        this.requestFocus();
    }

}
