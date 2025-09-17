public class Rational {
    long numerator, denominator;

    class Illegal extends Exception {
        String reason;
        Illegal(String reason) {
            this.reason = reason;
        }
    }

    // Default constructor → 0/1
    Rational() {
        numerator = 0;
        denominator = 1;
    }

    // Constructor with values
    Rational(long numerator, long denominator) throws Illegal {
        if (denominator == 0) {
            throw new Illegal("Denominator cannot be zero");
        }
        this.numerator = numerator;
        this.denominator = denominator;

        // keep denominator positive
        if (this.denominator < 0) {
            this.numerator = -this.numerator;
            this.denominator = -this.denominator;
        }
        simplestForm();
    }

    // Reduce fraction
    private void simplestForm() {
        long computeGCD = GCD(Math.abs(numerator), Math.abs(denominator));
        numerator /= computeGCD;
        denominator /= computeGCD;
    }

    // Greatest Common Divisor
    private long GCD(long a, long b) {
        if (b == 0) return a;
        return GCD(b, a % b);
    }

    public void add(Rational x) {
        numerator = (numerator * x.denominator) + (x.numerator * denominator);
        denominator = denominator * x.denominator;
        simplestForm();
    }

    public void subtract(Rational x) {
        numerator = (numerator * x.denominator) - (x.numerator * denominator);
        denominator = denominator * x.denominator;
        simplestForm();
    }

    public void multiply(Rational x) {
        numerator = numerator * x.numerator;
        denominator = denominator * x.denominator;
        simplestForm();
    }

    public void divide(Rational x) {
        numerator = numerator * x.denominator;
        denominator = denominator * x.numerator;
        if (denominator == 0) {
            throw new ArithmeticException("Division by zero rational");
        }
        if (denominator < 0) {
            numerator = -numerator;
            denominator = -denominator;
        }
        simplestForm();
    }

    public boolean equals(Object o) {
        if (!(o instanceof Rational)) return false;
        Rational x = (Rational) o;
        return (numerator == x.numerator && denominator == x.denominator);
    }

    public long compareTo(Object o) {
        Rational x = (Rational) o;
        long left = numerator * x.denominator;
        long right = x.numerator * denominator;
        if (left < right) return -1;
        if (left > right) return 1;
        return 0;
    }

    public String toString() {
        if (denominator == 1) return String.valueOf(numerator);
        return numerator + "/" + denominator;
    }

    public static void main(String[] args) {
        System.out.println("This is Rational class.");
    }
}
