import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

public class RationalTest {
    Rational r1;
    Rational r2;

    /***
     * This method will be called every time before the other @Test method
     * is called.
     */
    @Before
    public void createRationals() {
        System.out.println("Initializing the two Rational numbers.");
        r1 = new Rational();
        r2 = new Rational();
    }

    /***
     * Test addition: 1/2 + 1/4 = 3/4
     */
    @Test
    public void testAdd() {
        r1.numerator = 1;
        r1.denominator = 2;
        r2.numerator = 1;
        r2.denominator = 4;
        r1.add(r2);
        Assert.assertEquals(3, r1.numerator);
        Assert.assertEquals(4, r1.denominator);
    }

    /***
     * Test subtraction: 1/2 - 1/4 = 1/4
     */
    @Test
    public void testSubtract() {
        r1.numerator = 1;
        r1.denominator = 2;
        r2.numerator = 1;
        r2.denominator = 4;
        r1.subtract(r2);
        Assert.assertEquals(1, r1.numerator);
        Assert.assertEquals(4, r1.denominator);
    }

    /***
     * Test multiplication: 2/3 * 3/4 = 1/2
     */
    @Test
    public void testMultiply() {
        r1.numerator = 2;
        r1.denominator = 3;
        r2.numerator = 3;
        r2.denominator = 4;
        r1.multiply(r2);
        Assert.assertEquals(1, r1.numerator);
        Assert.assertEquals(2, r1.denominator);
    }

    /***
     * Test division: 1/2 ÷ 2/3 = 3/4
     */
    @Test
    public void testDivide() {
        r1.numerator = 1;
        r1.denominator = 2;
        r2.numerator = 2;
        r2.denominator = 3;
        r1.divide(r2);
        Assert.assertEquals(3, r1.numerator);
        Assert.assertEquals(4, r1.denominator);
    }

    /***
     * Test equals: 1/2 == 2/4
     */
    @Test
    public void testEquals() throws Exception {
        r1 = new Rational(1, 2);
        r2 = new Rational(2, 4);
        Assert.assertTrue(r1.equals(r2));
    }

    /***
     * Test compareTo: 1/3 < 1/2
     */
    @Test
    public void testCompareTo() throws Exception {
        r1 = new Rational(1, 3);
        r2 = new Rational(1, 2);
        Assert.assertEquals(-1, r1.compareTo(r2));
    }

    /***
     * Test toString: 2/1 should be "2"
     */
    @Test
    public void testToString() throws Exception {
        r1 = new Rational(2, 1);
        Assert.assertEquals("2", r1.toString());
    }

    /***
     * Test constructor with negative denominator
     * 1/-2 should become -1/2
     */
    @Test
    public void testConstructorNegativeDenominator() throws Exception {
        r1 = new Rational(1, -2);
        Assert.assertEquals(-1, r1.numerator);
        Assert.assertEquals(2, r1.denominator);
    }

    /***
     * This method will be called every time after the other @Test method
     * is called.
     */
    @After
    public void clearUp() {
        System.out.println("Clear up the two Rational numbers.");
        r1 = null;
        r2 = null;
    }
}
