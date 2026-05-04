public class UseCase2_FeetAndInchesEquality {

    /*
     UC2 - Feet and Inches Measurement Equality

     Preconditions:
     - Two values in feet and inches are provided.

     Main Flow:
     - Validate feet values
     - Validate inch values
     - Create Feet and Inch objects
     - Compare values separately

     Postconditions:
     - Returns true/false for both comparisons
    */

    public static boolean compareFeet(double v1, double v2) {
        Feet f1 = new Feet(v1);
        Feet f2 = new Feet(v2);
        return f1.equals(f2);
    }

    public static boolean compareInch(double v1, double v2) {
        Inch i1 = new Inch(v1);
        Inch i2 = new Inch(v2);
        return i1.equals(i2);
    }

    public static void main(String[] args) {

        double feet1 = 5.0;
        double feet2 = 5.0;

        double inch1 = 10.0;
        double inch2 = 10.0;

        boolean feetResult = compareFeet(feet1, feet2);
        boolean inchResult = compareInch(inch1, inch2);

        System.out.println("Feet equal? " + feetResult);
        System.out.println("Inches equal? " + inchResult);
    }
}