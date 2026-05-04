public class UseCase10_GenericQuantity {

    static class Quantity<U extends IMeasurable> {

        private double value;
        private U unit;

        public Quantity(double value, U unit) {
            if (unit == null || !Double.isFinite(value)) {
                throw new IllegalArgumentException("Invalid input");
            }
            this.value = value;
            this.unit = unit;
        }

        // Equality
        public boolean equals(Quantity<U> other) {
            if (other == null) return false;

            double thisBase = unit.toBase(value);
            double otherBase = other.unit.toBase(other.value);

            return Math.abs(thisBase - otherBase) < 0.0001;
        }

        // Conversion
        public Quantity<U> convertTo(U targetUnit) {
            double base = unit.toBase(value);
            double result = targetUnit.fromBase(base);
            return new Quantity<>(result, targetUnit);
        }

        // Addition (same unit)
        public Quantity<U> add(Quantity<U> other) {
            double sumBase = unit.toBase(value) + other.unit.toBase(other.value);
            double result = unit.fromBase(sumBase);
            return new Quantity<>(result, unit);
        }

        // Addition (target unit)
        public Quantity<U> add(Quantity<U> other, U targetUnit) {
            double sumBase = unit.toBase(value) + other.unit.toBase(other.value);
            double result = targetUnit.fromBase(sumBase);
            return new Quantity<>(result, targetUnit);
        }

        @Override
        public String toString() {
            return value + " " + unit.getUnitName();
        }
    }

    public static void main(String[] args) {

        // LENGTH
        Quantity<LengthUnit> l1 = new Quantity<>(1, LengthUnit.FEET);
        Quantity<LengthUnit> l2 = new Quantity<>(12, LengthUnit.INCH);

        System.out.println("Length Equal: " + l1.equals(l2));

        // WEIGHT
        Quantity<WeightUnit> w1 = new Quantity<>(1, WeightUnit.KG);
        Quantity<WeightUnit> w2 = new Quantity<>(1000, WeightUnit.GRAM);

        System.out.println("Weight Equal: " + w1.equals(w2));

        // ADDITION
        System.out.println("Length Add: " + l1.add(l2));

        // CONVERSION
        System.out.println("Weight Convert: " + w1.convertTo(WeightUnit.POUND));
    }
}