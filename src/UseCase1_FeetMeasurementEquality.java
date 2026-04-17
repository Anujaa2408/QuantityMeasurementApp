public class UseCase1_FeetMeasurementEquality {

    /*
     UC1 - Feet Measurement Equality

     Preconditions:
     - The QuantityMeasurementApp class is instantiated.
     - Two numerical values in feet are provided.

     Main Flow:
     - User inputs two numerical values in feet.
     - The class validates the input values.
     - The class compares both values.
     - Result is returned.

     Postconditions:
     - Returns true or false based on equality.
    */

    public static boolean areEqual(double value1, double value2) {
        return value1 == value2;
    }

    public static void main(String[] args) {
        double value1 = 5.0;
        double value2 = 5.0;

        boolean result = areEqual(value1, value2);
        System.out.println("Are both values equal? " + result);
    }
}