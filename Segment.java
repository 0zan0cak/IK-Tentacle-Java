
public class Segment {

    Vector2D a; // Start Point
    Vector2D b; // End Point
    double length;
    double angle;

    public Segment(double startX, double startY, double length, double angle) {
        a = new Vector2D(startX, startY);
        this.length = length;
        this.angle = angle;
        calculateB();
    }

    public final void calculateB() {
        double bx = a.x + length * Math.cos(angle);
        double by = a.y + length * Math.sin(angle);
        b = new Vector2D(bx, by);
    }

    public void follow(double targetX, double targetY) {
        double dx = targetX - a.x;
        double dy = targetY - a.y;
        this.angle = Math.atan2(dy, dx);

        a.x = targetX - Math.cos(angle) * length;
        a.y = targetY - Math.sin(angle) * length;

        calculateB();
    }
}
