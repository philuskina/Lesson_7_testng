import org.testng.Assert;
import org.testng.annotations.Test;

public class FactorialCalculatorTestNg {

    @Test
    public void testFactorialOfZero() {
        Assert.assertEquals(FactorialCalculator.factorial(0), 1L);
    }

    @Test
    public void testFactorialOfOne() {
        Assert.assertEquals(FactorialCalculator.factorial(1), 1L);
    }

    @Test
    public void testFactorialOfFive() {
        Assert.assertEquals(FactorialCalculator.factorial(5), 120L);
    }

    @Test
    public void testFactorialOfTen() {
        Assert.assertEquals(FactorialCalculator.factorial(10), 3628800L);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testFactorialOfNegativeNumber() {
        FactorialCalculator.factorial(-3);
    }
}