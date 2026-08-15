public class ComplexNumber {
    private double real;
    private double imaginary;

    // 1. Null Constructor
    public ComplexNumber() {
        this.real = 0.0;
        this.imaginary = 0.0;
    }

    // 2. Parameterized Constructor
    public ComplexNumber(double real, double imaginary) {
        this.real = real;
        this.imaginary = imaginary;
    }

    // 3. Copy Constructor
    public ComplexNumber(ComplexNumber obj) {
        this.real = obj.real;
        this.imaginary = obj.imaginary;
    }

    // Getters
    public double getReal() {
        return real;
    }

    public double getImaginary() {
        return imaginary;
    }

    // Setters
    public void setReal(double real) {
        this.real = real;
    }

    public void setImaginary(double imaginary) {
        this.imaginary = imaginary;
    }

    // Add
    public ComplexNumber add(ComplexNumber obj) {
        double realPart = this.real + obj.real;
        double imagPart = this.imaginary + obj.imaginary;
        return new ComplexNumber(realPart, imagPart);
    }

    // Subtract
    public ComplexNumber sub(ComplexNumber obj) {
        double realPart = this.real - obj.real;
        double imagPart = this.imaginary - obj.imaginary;
        return new ComplexNumber(realPart, imagPart);
    }

    // Multiply
    public ComplexNumber multiply(ComplexNumber obj) {
        double realPart = (this.real * obj.real) - (this.imaginary * obj.imaginary);
        double imagPart = (this.real * obj.imaginary) + (this.imaginary * obj.real);
        return new ComplexNumber(realPart, imagPart);
    }

    // Divide
    public ComplexNumber divide(ComplexNumber obj) {
        double denominator = (obj.real * obj.real) + (obj.imaginary * obj.imaginary);
        
        if(denominator == 0) {
            System.out.println("Error: Division by zero");
            return new ComplexNumber(0, 0);
        }
        
        double realPart = ((this.real * obj.real) + (this.imaginary * obj.imaginary)) / denominator;
        double imagPart = ((this.imaginary * obj.real) - (this.real * obj.imaginary)) / denominator;
        
        return new ComplexNumber(realPart, imagPart);
    }

    @Override
    public String toString() {
        if (imaginary >= 0) {
            return real + " + " + imaginary + "i";
        } else {
            return real + " - " + (-imaginary) + "i";
        }
    }
}