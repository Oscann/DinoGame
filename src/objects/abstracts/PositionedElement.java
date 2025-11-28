package objects.abstracts;

import objects.position.Coordinates;
import ui.Window;

public abstract class PositionedElement {
    protected Coordinates position;
    protected int width, height;

    public boolean isIn(Coordinates coord) {
        boolean isInX = coord.getX() >= position.getX() && coord.getX() <= position.getX() + width;
        boolean isInY = coord.getY() >= position.getY() && coord.getY() <= position.getY() + height;

        return isInX && isInY;
    }

    public boolean isOutOfScreen() {
        return this.position.getX() < -this.width ||
                this.position.getX() > Window.screenHeight ||
                this.position.getY() > Window.screenHeight ||
                this.position.getY() < -this.height;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public Coordinates getPosition() {
        return position;
    }
}
