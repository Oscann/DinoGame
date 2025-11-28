package objects.position;

public class Coordinates {
    protected int x, y;
    protected Coordinates origin;

    public Coordinates(Coordinates baseCoord) {
        this.x = baseCoord.getX();
        this.y = baseCoord.getY();
    }

    public Coordinates(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void move(int dx, int dy) {
        this.x += dx;
        this.y += dy;
    }

    public void move(Vector vector) {
        this.x += vector.dx;
        this.y += vector.dy;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }

    public float getRealX() {
        return this.x + origin.x;
    }

    public float getRealY() {
        return this.y + origin.y;
    }

    public void setOrigin(Coordinates origin) {
        this.origin = origin;
    }

    public Coordinates getOrigin() {
        return origin;
    }

    public String toString() {
        System.out.println(this.x);
        return String.format("<Coordinates: [%.2f,%.2f]>", this.x, this.y);
    }

    public Coordinates copy() {
        return new Coordinates(this.x, this.y);
    }
}
