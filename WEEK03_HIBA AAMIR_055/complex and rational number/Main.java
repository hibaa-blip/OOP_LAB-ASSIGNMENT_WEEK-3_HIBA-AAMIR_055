public class Main {
    public static void main(String[] args) {
        
        System.out.println("COMPLEX NUMBER TEST ");

        ComplexNumber c1 = new ComplexNumber(8, 4); 
        ComplexNumber c2 = new ComplexNumber(2, 2);  
        ComplexNumber cCopy = new ComplexNumber(c1);  
        
        ComplexNumber cSum = c1.add(c2);
        ComplexNumber cSub = c1.sub(c2);
        ComplexNumber cMul = c1.multiply(c2);
        ComplexNumber cDiv = c1.divide(c2);

        System.out.println("c2 Real: " + c2.getReal() + ", Imag: " + c2.getImaginary());
        c1.setReal(10);
        c1.setImaginary(5);
        
        System.out.println("c1 after setter: " + c1);
        System.out.println("Copy: " + cCopy);
        System.out.println("Sum: " + cSum);
        System.out.println("Sub: " + cSub);
        System.out.println("Mul: " + cMul);
        System.out.println("Div: " + cDiv);

        
        System.out.println("\n RATIONAL NUMBER TEST ");
        
        RationalNumber r1 = new RationalNumber(3, 4);  
        RationalNumber r2 = new RationalNumber(2, 5);  
        RationalNumber rCopy = new RationalNumber(r1);
        
        RationalNumber rSum = r1.add(r2);
        RationalNumber rSub = r1.sub(r2);
        RationalNumber rMul = r1.multiply(r2);
        RationalNumber rDiv = r1.divide(r2);

        System.out.println("r2 Numerator: " + r2.getNumerator() + ", Denominator: " + r2.getDenominator());
        r1.setNumerator(7);
        r1.setDenominator(8);
        
        System.out.println("r1 after setter: " + r1);
        System.out.println("Copy: " + rCopy);
        System.out.println("Sum: " + rSum);
        System.out.println("Sub: " + rSub);
        System.out.println("Mul: " + rMul);
        System.out.println("Div: " + rDiv);
    }
}