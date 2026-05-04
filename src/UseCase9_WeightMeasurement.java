public class UseCase9_WeightMeasurement {

    /*
     UC9 - Weight Measurement

     Units:
     - KG (base)
     - GRAM
     - POUND
    */

    static class QuantityWeight {
        private double value;
        private WeightUnit unit;

        public QuantityWeight(double value, WeightUnit unit) {
            this.value = value;
            this.unit = unit;
        }

        // Equality
        public boolean equals(QuantityWeight other) {
            double thisKg = unit.toBase(value);
            double otherKg = other.unit.toBase(other.value);
            return Math.abs(thisKg - otherKg) < 0.0001;
        }

        // Conversion
        public QuantityWeight convertTo(WeightUnit targetUnit) {
            double base = unit.toBase(value);
            double result = targetUnit.fromBase(base);
            return new QuantityWeight(result, targetUnit);
        }

        // Addition with target unit
        public QuantityWeight add(QuantityWeight other, WeightUnit targetUnit) {
            double sumKg = unit.toBase(value) + other.unit.toBase(other.value);
            double result = targetUnit.fromBase(sumKg);
            return new QuantityWeight(result, targetUnit);
        }

        @Override
        public String toString() {
            return value + " " + unit;
        }
    }

    public static void main(String[] args) {

        QuantityWeight w1 = new QuantityWeight(1, WeightUnit.KG);
        QuantityWeight w2 = new QuantityWeight(1000, WeightUnit.GRAM);

        // Equality
        System.out.println("Equal? " + w1.equals(w2));

        // Conversion
        System.out.println("KG to Pound: " + w1.convertTo(WeightUnit.POUND));

        // Addition
        QuantityWeight result = w1.add(w2, WeightUnit.KG);
        System.out.println("Addition Result: " + result);
    }
}