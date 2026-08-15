public class RationalNumber{
    private int numerator;   // uper part
    private int denominator; // bottom part

    //  Null Constructor
    public RationalNumber() {
        this.numerator = 0;
        this.denominator = 1;
    }

    //  Parameterized Constructor
    public RationalNumber(int numerator, int denominator) {
        if(denominator == 0) {
            System.out.println("Error: Denominator cannot be 0");
            this.numerator = 0;
            this.denominator = 1;
        } else {
            this.numerator = numerator;
            this.denominator = denominator;
        }
    }

    // Copy Constructor
    public RationalNumber(RationalNumber obj) {
        this.numerator = obj.numerator;
        this.denominator = obj.denominator;
    }

    // ===== GETTERS =====
    public int getNumerator() {
        return numerator;
    }

    public int getDenominator() {
        return denominator;
    }

    // ===== SETTERS =====
    public void setNumerator(int numerator) {
        this.numerator = numerator;
    }

    public void setDenominator(int denominator) {
        if(denominator == 0) {
            System.out.println("Error: Denominator cannot be 0");
        } else {
            this.denominator = denominator;
        }
    }

    // ===== OPERATIONS =====
    // Addition: a/b + c/d = (ad+bc)/bd
    public RationalNumber add(RationalNumber obj) {
        int num = (this.numerator * obj.denominator) + (obj.numerator * this.denominator);
        int den = this.denominator * obj.denominator;
        return new RationalNumber(num, den);
    }

    // Subtraction: a/b - c/d = (ad-bc)/bd
    public RationalNumber sub(RationalNumber obj) {
        int num = (this.numerator * obj.denominator) - (obj.numerator * this.denominator);
        int den = this.denominator * obj.denominator;
        return new RationalNumber(num, den);
    }

    // Multiplication: a/b * c/d = ac/bd
    public RationalNumber multiply(RationalNumber obj) {
        int num = this.numerator * obj.numerator;
        int den = this.denominator * obj.denominator;
        return new RationalNumber(num, den);
    }
    
    // Division: a/b / c/d = ad/bc
    public RationalNumber divide(RationalNumber obj) {
        if(obj.numerator == 0) {
            System.out.println("Error: Division by zero");
            return new RationalNumber(0, 1);
        }
        int num = this.numerator * obj.denominator;
        int den = this.denominator * obj.numerator;
        return new RationalNumber(num, den);
    }

    // For printing nicely: 3/4
    @Override
    public String toString() {
        return numerator + "/" + denominator;
    }
}