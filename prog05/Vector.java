package prog05;
public class Vector
{
    private double x;
    private double y;

    public Vector() {
        x = y = 0;
    }

    public Vector(double x, double y)
    {
        this.x = x;
        this.y = y;
    }

    public Vector add(Vector v)
    {
        return new Vector(this.x + v.x, this.y + v.y);
    }
    public double direction()
    {
        double angle = Math.toDegrees(Math.atan2(y, x));
        if (angle < 0) angle += 360;
        return angle;
    }
    public Vector subtract(Vector v) {
        return new Vector(this.x - v.x, this.y - v.y);
    }
    @Override
    public String toString()
    {
        return "Vector (" + x + ", " + y + ")";
    }

    public double getX() {
        return x;
    }
    public double getY() {
        return y;
    }
    public double magnitude() {
        return Math.sqrt(x * x + y * y);
    }
    public Vector neg() {
        return new Vector(-x, -y);
    }
    public void setX(double x) {
        this.x = x;
    }
    public void setY(double y) {
        this.y = y;
    }
}
