import org.testng.Assert;
import org.testng.annotations.Test;

public class ArithmeticOperationsTestNg {

    @Test
    public void testAddition() {
        Assert.assertEquals(ArithmeticOperations.add(5, 3), 8);
    }

    @Test
    public void testSubtraction() {
        Assert.assertEquals(ArithmeticOperations.subtract(10, 4), 6);
    }

    @Test
    public void testMultiplication() {
        Assert.assertEquals(ArithmeticOperations.multiply(7, 6), 42);
    }

    @Test
    public void testDivision() {
        Assert.assertEquals(ArithmeticOperations.divide(20, 4), 5);
    }

    @Test(expectedExceptions = ArithmeticException.class)
    public void testDivisionByZero() {
        ArithmeticOperations.divide(10, 0);
    }
}