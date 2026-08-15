public class Main {
    public static void main(String[] args) {
        
        System.out.println("POINT CLASS TEST");
        // Null constructor
        Point p0 = new Point();
        System.out.println("Null Point p0: " + p0);

        // Parameterized constructor
        Point p1 = new Point(8, 6);
        Point p2 = new Point(2, 3);
        System.out.println("p1: " + p1);
        System.out.println("p2: " + p2);

        // Copy constructor
        Point pCopy = new Point(p1);
        System.out.println("Copy of p1: " + pCopy);

        // Getters
        System.out.println("p1 X: " + p1.getX() + ", Y: " + p1.getY());

        // Operations
        Point pAdd = p1.addition(p2);
        Point pSub = p1.subtraction(p2);
        Point pMul = p1.multiplication(p2);
        Point pDiv = p1.division(p2);
        System.out.println("Addition p1+p2: " + pAdd);
        System.out.println("Subtraction p1-p2: " + pSub);
        System.out.println("Multiplication p1*p2: " + pMul);
        System.out.println("Division p1/p2: " + pDiv);

        System.out.println("\nVECTOR CLASS TEST");
        // Null constructor
        Vector v0 = new Vector();
        System.out.println("Null Vector v0: " + v0);

        // 2D Parameterized
        Vector v1 = new Vector(3, 4);
        // 3D Parameterized
        Vector v2 = new Vector(1, 2, 2);
        System.out.println("v1 2D: " + v1);
        System.out.println("v2 3D: " + v2);

        // Copy constructor
        Vector vCopy = new Vector(v2);
        System.out.println("Copy of v2: " + vCopy);

        // Getters
        System.out.println("v2 X: " + v2.getX() + ", Y: " + v2.getY() + ", Z: " + v2.getZ());

        // Operations
        System.out.println("Magnitude of v2: " + v2.magnitude());
        System.out.println("Dot Product v1.v2: " + v1.dotProduct(v2));
        System.out.println("Cross Product v1 x v2: " + v1.crossProduct(v2));
        System.out.println("Normalize v2: " + v2.normalize());
        System.out.println("Projection of v2 on v1: " + v2.projection(v1));

        System.out.println("\nLINE CLASS TEST");
        // Null constructor
        Line line0 = new Line();
        System.out.println("Null Line: " + line0);

        // Parameterized constructor
        Line line1 = new Line(p1, p2);
        System.out.println("Line1: " + line1);

        // Copy constructor
        Line lineCopy = new Line(line1);
        System.out.println("Copy of Line1: " + lineCopy);

        // Getters
        System.out.println("Line1 Point A: " + line1.getA());
        System.out.println("Line1 Point B: " + line1.getB());

        // Operations
        System.out.println("Length of Line1: " + line1.distance());
        System.out.println("Slope of Line1: " + line1.slope());

        Line line2 = new Line(new Point(0,0), new Point(4,6));
        Point intersect = line1.intersection(line2);
        System.out.println("Intersection of line1 and line2: " + intersect);

        System.out.println("\nTRIANGLE CLASS TEST");
        // Constructor with 3 Points
        Triangle tri1 = new Triangle(p0, p1, p2);
        System.out.println("Triangle 1 with 3 Points:");
        System.out.println(tri1);

        // Constructor with 3 Lines
        Line l1 = new Line(p0, p1);
        Line l2 = new Line(p1, p2);
        Line l3 = new Line(p2, p0);
        Triangle tri2 = new Triangle(l1, l2, l3);
        System.out.println("\nTriangle 2 with 3 Lines:");
        System.out.println(tri2);

        // Getters for Triangle
        System.out.println("\nTri1 Getters Test:");
        System.out.println("Points: " + tri1.getp1() + ", " + tri1.getp2() + ", " + tri1.getp3());
        System.out.println("Lines: " + tri1.getl1() + ", " + tri1.getl2() + ", " + tri1.getl3());
        
        System.out.println("\nALL TESTS COMPLETED");
    }
}