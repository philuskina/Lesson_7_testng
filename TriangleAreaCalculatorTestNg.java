import org.testng.Assert;
import org.testng.annotations.Test;

public class TriangleAreaCalculatorTestNg {

    @Test
    public void testValidAreaCalculation() {
        double area = TriangleAreaCalculator.calculateArea(10.0, 5.0);
        Assert.assertEquals(area, 25.0, 0.001);
    }

    @Test
    public void testAreaWithDecimalValues() {
        double area = TriangleAreaCalculator.calculateArea(3.5, 2.0);
        Assert.assertEquals(area, 3.5, 0.001);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testNegativeBase() {
        TriangleAreaCalculator.calculateArea(-4.0, 5.0);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testNegativeHeight() {
        TriangleAreaCalculator.calculateArea(4.0, -5.0);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testZeroBase() {
        TriangleAreaCalculator.calculateArea(0.0, 5.0);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testZeroHeight() {
        TriangleAreaCalculator.calculateArea(4.0, 0.0);
    }
}