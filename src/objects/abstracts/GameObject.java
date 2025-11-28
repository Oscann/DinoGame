package objects.abstracts;

import java.awt.Graphics;

import objects.position.Vector;

public abstract class GameObject extends PositionedElement {
    public boolean isStatic = false;
    protected Vector velocity = new Vector(0, 0);

    public abstract void render(Graphics g);

    public abstract void update();

    public Vector getVelocity() {
        return velocity;
    }

    public void setVelocity(Vector velocity) {
        this.velocity = velocity;
    }
}
