public class Point {
    private double x;
    private double y;

    public Point(){
        this.x = 0.0;
        this.y = 0.0;
    }
    
    public Point(double x , double y){
        this.x = x;
        this.y = y;
    }

    public Point(Point p){
        this.x = p.x;
        this.y = p.y;
    }

    public Point addition(Point other){
        return new Point(this.x + other.x , this.y + other.y);
    }

    public Point subtraction(Point other){
        return new Point(this.x - other.x , this.y - other.y); // Seedha subtraction
    }

    public Point multiplication(Point other){
        return new Point(this.x * other.x , this.y * other.y);
    }

    public Point division(Point other){
        if(other.x == 0 || other.y == 0){
            System.out.println("Division cannot be done"); 
            return new Point(0.0,0.0);
        }
        else{
            return new Point(this.x / other.x , this.y / other.y);
        }
    }

   
    public double getX(){
        return x;
    }

    public double getY(){
        return y;
    }

    @Override
    public String toString(){
        return "(" + x + "," + y + ")"; 
    }
}