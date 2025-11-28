package core.gamestate;

import java.awt.Graphics;

import input.keyboard.KeyInputs;
import input.mouse.MouseInputs;

public abstract class State {
    protected MouseInputs mouseInputs;
    protected KeyInputs keyInputs;

    public abstract void render(Graphics g);

    public abstract void update();

    public abstract void restart();

    public MouseInputs getMouseInputs() {
        return mouseInputs;
    }

    public KeyInputs getKeyInputs() {
        return keyInputs;
    }
}
