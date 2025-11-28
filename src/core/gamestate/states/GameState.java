package core.gamestate.states;

import java.awt.Color;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.util.LinkedList;
import java.util.Random;

import core.App;
import core.gamestate.State;
import input.configurations.GameStateKeyInputs;
import objects.Dinosaur;
import objects.Obstacle;
import objects.abstracts.GameObject;
import objects.position.Vector;
import ui.Window;

public class GameState extends State {

    public static final int GROUND_LEVEL = (int) (Window.screenHeight - Window.screenSizeUnit * 8);
    public static final Vector GRAVITY_ACC = new Vector(0, Window.screenSizeUnit / 128);
    public static final int MIN_TICKS_PER_OBSTACLE = 100;
    public static final int MAX_TICKS_PER_OBSTACLE = 550;

    private Random random = new Random();
    private int ticksToNextObstacle = 350;
    private int ticksLastObstacle = 0;
    private int ticksFromStart = 0;

    private Dinosaur player;
    private LinkedList<GameObject> objects = new LinkedList<>();

    private boolean playerHasLost = false;

    public GameState() {
        this.player = new Dinosaur(this);
        this.keyInputs = new GameStateKeyInputs(this);
    }

    @Override
    public void render(Graphics g) {
        g.setColor(new Color(64, 64, 64));
        g.fillRect(0, 0, Window.screenWidth, Window.screenHeight);

        g.setColor(Color.white);

        g.drawLine(0, GROUND_LEVEL, Window.screenWidth, GROUND_LEVEL);

        player.render(g);

        for (GameObject obj : objects) {
            obj.render(g);
        }

        String time = String.format("%d", (int) (ticksFromStart / App.UPS));
        FontMetrics metrics = g.getFontMetrics();
        int textX = Window.screenWidth - (int) (metrics.stringWidth(time) + 2 * Window.screenSizeUnit);

        g.drawString(time, textX, 100);
    }

    @Override
    public void update() {
        if (playerHasLost)
            return;

        player.update();

        for (GameObject obj : objects) {
            obj.update();
        }

        if (ticksLastObstacle >= ticksToNextObstacle) {
            createObstacle();
            ticksLastObstacle = 0;
            ticksToNextObstacle = random.nextInt(MAX_TICKS_PER_OBSTACLE - MIN_TICKS_PER_OBSTACLE)
                    + MIN_TICKS_PER_OBSTACLE;
        } else {
            ticksLastObstacle++;
        }

        destroyLastObstacle();

        ticksFromStart++;
    }

    @Override
    public void restart() {
    }

    public void createObstacle() {
        objects.add(new Obstacle(this));
    }

    public void destroyLastObstacle() {
        GameObject obstacle = objects.peek();

        if (obstacle == null)
            return;

        if (obstacle.getPosition().getX() < -obstacle.getWidth())
            objects.remove();

    }

    public LinkedList<GameObject> getObjects() {
        return objects;
    }

    public Dinosaur getPlayer() {
        return player;
    }

    public int getTicksFromStart() {
        return ticksFromStart;
    }

    public void setPlayerHasLost(boolean value) {
        this.playerHasLost = value;
    }
}
