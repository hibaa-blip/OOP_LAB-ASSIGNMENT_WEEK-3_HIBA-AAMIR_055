public class Vector { 

    private double x;
    private double y;
    private double z;

    public Vector(){ 
        this.x = 0.0;
        this.y = 0.0; 
        this.z = 0.0;
    }

    public Vector(double x , double y){
        this.x = x;
        this.y = y;
        this.z = 0.0;
    }

    public Vector(double x , double y , double z){
        this.x = x;
        this.y = y;
        this.z = z;
    }

    public Vector(Vector v){ 
        this.x = v.x;
        this.y = v.y;
        this.z = v.z;
    }

    public double magnitude(){
        return Math.sqrt(x*x + y*y + z*z);
    }

    public double dotProduct(Vector other) {
        return (this.x * other.x) + (this.y * other.y) + (this.z * other.z);
    }
    
    public Vector crossProduct(Vector other) {
        double newX = (this.y * other.z) - (this.z * other.y);
        double newY = (this.z * other.x) - (this.x * other.z);
        double newZ = (this.x * other.y) - (this.y * other.x);
        return new Vector(newX, newY, newZ);
    }
    
    public Vector normalize() {
        double mag = this.magnitude();
        if (mag == 0) {
            return new Vector(0, 0, 0);
        } else {
            return new Vector(this.x/mag, this.y/mag, this.z/mag);
        }
    }
    
    public Vector projection(Vector other) {
        double dot = this.dotProduct(other); 
        double magSq = other.magnitude() * other.magnitude(); 
        if (magSq == 0) {
            return new Vector(0, 0, 0);
        } else {
            double scalar = dot / magSq;
            return new Vector(other.x * scalar, other.y * scalar, other.z * scalar);
        }
    }
    
    public double getX() {
        return this.x;
    }
    
    public double getY() {
        return this.y;
    }
    
    public double getZ() {
        return this.z;
    }
    
    @Override
    public String toString() {
        return "(" + x + ", " + y + ", " + z + ")";
    }
}