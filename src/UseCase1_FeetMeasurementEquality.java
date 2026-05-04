public class UseCase1_FeetMeasurementEquality {

    /*
     UC1 - Feet Measurement Equality

     Preconditions:
     - Two numerical values in feet are provided.

     Main Flow:
     - User inputs two numerical values.
     - Values are validated.
     - Compared for equality.

     Postconditions:
     - Returns true or false.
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