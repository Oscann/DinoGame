package objects;

import java.awt.Graphics;

import core.gamestate.states.GameState;
import objects.abstracts.GameObject;
import objects.position.Coordinates;
import objects.position.Vector;
import ui.Window;

public class Dinosaur extends GameObject {

    private final static int JUMP_SPEED = (int) (-0.375 * Window.screenSizeUnit);
    private final static float CROUCHING_HEIGHT_RATE = 0.6f;
    private final static int BASIC_WIDTH = (int) (2 * Window.screenSizeUnit);
    private final static int BASIC_HEIGHT = (int) (4 * Window.screenSizeUnit);

    private boolean isOnAir = false;
    private boolean isCrouching = false;
    private GameState gameState;

    public Dinosaur(GameState gameState) {
        this.gameState = gameState;

        this.width = BASIC_WIDTH;
        this.height = BASIC_HEIGHT;

        this.position = new Coordinates((int) (4 * Window.screenSizeUnit),
                GameState.GROUND_LEVEL - this.height);
        this.position.setOrigin(new Coordinates(0, 0));
    }

    @Override
    public void render(Graphics g) {
        g.fillRect(this.position.getX(), this.position.getY(), width, height);
    }

    @Override
    public void update() {

        this.position.move(velocity);

        handleFloorCollision();
        handleObstacleCollision();
    }

    public void handleFloorCollision() {
        if (this.position.getY() + height < GameState.GROUND_LEVEL) {
            this.isOnAir = true;
            this.velocity.setDy(velocity.getDy() + GameState.GRAVITY_ACC.getDy());
        } else {
            this.setVelocity(new Vector(0, 0));
            this.position.setY(GameState.GROUND_LEVEL - height);
            this.isOnAir = false;
        }
    }

    public void handleObstacleCollision() {
        for (GameObject obstacle : gameState.getObjects()) {
            boolean hasCollision = obstacle.isIn(new Coordinates(position)) ||
                    obstacle.isIn(new Coordinates(position.getX(), position.getX() + height)) ||
                    obstacle.isIn(new Coordinates(position.getX() + width, position.getY())) ||
                    obstacle.isIn(new Coordinates(position.getX() + width, position.getY() + height));

            if (hasCollision)
                gameState.setPlayerHasLost(true);
        }
    }

    public void jump() {
        if (!isOnAir && !isCrouching)
            this.getVelocity().setDy(JUMP_SPEED);
    }

    public void setIsCrouching(boolean isCrouching) {
        this.isCrouching = !isOnAir && isCrouching;

        this.height = (int) ((isCrouching ? CROUCHING_HEIGHT_RATE : 1) * BASIC_HEIGHT);

        if (isCrouching)
            this.position.setY(GameState.GROUND_LEVEL - this.height);
    }

}
