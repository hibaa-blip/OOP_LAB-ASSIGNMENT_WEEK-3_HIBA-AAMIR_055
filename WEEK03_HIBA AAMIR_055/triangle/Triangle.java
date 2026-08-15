public class Triangle {
    private Point p1, p2, p3;
    private Line l1, l2, l3;
    
    
    public Triangle(Point p1, Point p2, Point p3) {
        this.p1 = p1;
        this.p2 = p2;
        this.p3 = p3;
        this.l1 = new Line(p1, p2);
        this.l2 = new Line(p2, p3);
        this.l3 = new Line(p3, p1);
    }
    
    
    public Triangle(Line l1, Line l2, Line l3) {
        this.l1 = l1;
        this.l2 = l2;
        this.l3 = l3;
        this.p1 = l1.getA();
        this.p2 = l1.getB();
        this.p3 = l2.getB(); 
    }
    
    public Point getp1() {
    return p1;
 }

    public Point getp2() {
    return p2; 
}
    public Point getp3() {
    return p3; 
}
    public Line getl1() {
    return l1; 
}
    public Line getl2() {
    return l2; 
}
    public Line getl3() {
    return l3; 
}
    
    @Override
    public String toString() {
        return "Points: " + p1 + ", " + p2 + ", " + p3 + "\nLines: " + l1 + ", " + l2 + ", " + l3;
    }
}