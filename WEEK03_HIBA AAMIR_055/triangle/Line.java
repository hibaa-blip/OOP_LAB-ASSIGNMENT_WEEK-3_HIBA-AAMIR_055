public class Line {
    private Point A; 
    private Point B; 
    
    public Line() {
        this.A = new Point(0, 0);
        this.B = new Point(0, 0);
    }
    
    public Line(Point A, Point B) {
        this.A = A;
        this.B = B;
    }
    
    public Line(Line other) {
        this.A = new Point(other.A.getX(), other.A.getY()); 
        this.B = new Point(other.B.getX(), other.B.getY());
    }
    
    public double distance() {
        double dx = B.getX() - A.getX();
        double dy = B.getY() - A.getY();
        return Math.sqrt(dx * dx + dy * dy);
    }
    
    public double slope() {
        double dx = B.getX() - A.getX();
        if (dx == 0) {
            System.out.println("Line is vertical and slope cannot be calculated");
            return 0; 
        } else {
            return (B.getY() - A.getY()) / dx;
        }
    }
    
    public Point intersection(Line other) {
        double m1 = this.slope();
        double m2 = other.slope();
        
        if (m1 == m2) {
            System.out.println("Lines are parallel, intersection cannot be done");
            return new Point(0, 0);
        } else {
            double c1 = A.getY() - m1 * A.getX();
            double c2 = other.A.getY() - m2 * other.A.getX();
            double x = (c2 - c1) / (m1 - m2);
            double y = m1 * x + c1;
            return new Point(x, y);
        }
    }

    public Point getA() {
        return this.A;
    }
    
    public Point getB() {
        return this.B;
    }
    
    @Override
    public String toString() {
        return "[" + A + " to " + B + "]";
    }
}