package input.configurations;

import java.awt.event.KeyEvent;

import core.gamestate.states.GameState;
import input.keyboard.KeyInputs;

public class GameStateKeyInputs extends KeyInputs {

    GameState gameState;

    public GameStateKeyInputs(GameState gameState) {
        this.gameState = gameState;
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }

    @Override
    public void keyPressed(KeyEvent e) {

        if (e.getKeyCode() == KeyEvent.VK_SPACE) {
            gameState.getPlayer().jump();
        }

        if (e.getKeyCode() == KeyEvent.VK_S) {
            gameState.getPlayer().setIsCrouching(true);
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_S) {
            gameState.getPlayer().setIsCrouching(false);
        }
    }

}
