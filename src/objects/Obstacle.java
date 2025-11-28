package objects;

import java.awt.Graphics;

import objects.abstracts.GameObject;
import objects.position.Coordinates;
import ui.Window;
import java.util.Random;

import core.App;
import core.gamestate.states.GameState;

public class Obstacle extends GameObject {
    private static final Random random = new Random();

    public static final int BASIC_HORIZONTAL_SPEED = (int) (-0.125 * Window.screenSizeUnit);
    public static final float SPEED_RATE_PER_SECOND = 1f / (App.UPS * 20);
    public static float HORIZONTAL_SPEED = 0;
    private EObstacleTypes type;
    private GameState gameState;

    public Obstacle(GameState gameState) {
        this.gameState = gameState;

        int typeIndex = random.nextInt(EObstacleTypes.values().length);
        this.type = EObstacleTypes.values()[typeIndex];
        this.height = type.height;
        this.width = type.width;

        this.position = new Coordinates(Window.screenWidth,
                GameState.GROUND_LEVEL - height - type.distanceFromTheGround);
    }

    @Override
    public void render(Graphics g) {
        g.fillRect(position.getX(), position.getY(), width, height);
    }

    @Override
    public void update() {
        this.velocity.setDx(calculateHorizontalSpeed());
        this.position.move(velocity);
    }

    public float calculateHorizontalSpeed() {
        return (BASIC_HORIZONTAL_SPEED
                * (1 + SPEED_RATE_PER_SECOND * gameState.getTicksFromStart()));
    }

    public enum EObstacleTypes {
        SMALL(2, 4, 0),
        LONG(3, 2.5f, 0),
        LOW_BIRD(2, 1, 3);

        public int width;
        public int height;
        public int distanceFromTheGround;

        EObstacleTypes(float widthLevel, float heightLevel, int distanceFromTheGround) {
            this.width = (int) (widthLevel * Window.screenSizeUnit);
            this.height = (int) (heightLevel * Window.screenSizeUnit);
            this.distanceFromTheGround = (int) (distanceFromTheGround * Window.screenSizeUnit);
        }
    }
}
