package objects.position;

public class Vector {
    protected float dx = 0, dy = 0;

    public Vector(float dx, float dy) {
        this.dx = dx;
        this.dy = dy;
    }

    public Vector(Vector v) {
        this.dx = v.dx;
        this.dy = v.dy;
    }

    public static Vector sum(Vector... vectors) {
        Vector result = new Vector(0, 0);

        for (Vector v : vectors) {
            result.dx += v.dx;
            result.dy += v.dy;
        }

        return result;
    }

    public float getDx() {
        return dx;
    }

    public float getDy() {
        return dy;
    }

    public void setDx(float dx) {
        this.dx = dx;
    }

    public void setDy(float dy) {
        this.dy = dy;
    }

    public float getModule() {
        if (this.dx + this.dy == 0)
            return 0;

        return Math.abs((float) Math.hypot(this.dx, this.dy));
    }

    public void setModule(float newModule) {
        float prevModule = getModule();

        if (prevModule == 0)
            return;

        this.dx = (dx / prevModule) * newModule;
        this.dy = (dy / prevModule) * newModule;
    }

    public Vector getDirectionalVector() {
        float module = this.getModule();

        if (module == 0)
            return new Vector(0, 0);

        Vector dirVector = new Vector(dx / module, dy / module);

        return dirVector;
    }

    public void invert() {
        this.setDx(this.getDx() * -1);
        this.setDy(this.getDy() * -1);
    }

    public Vector copy() {
        return new Vector(this.dx, this.dy);
    }

    @Override
    public String toString() {
        return String.format("<Vector [%.2f, %.2f]>", this.dx, this.dy);
    }
}
