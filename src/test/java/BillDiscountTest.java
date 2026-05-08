import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class BillDiscountTest {

    @Test
    public void testAbove5000Discount() {

        double result =
                BillDiscount.calculateFinalAmount(6000);

        assertEquals(5400.0, result, 0.01);
    }

    @Test
    public void testBetween2000And5000Discount() {

        double result =
                BillDiscount.calculateFinalAmount(3000);

        assertEquals(2850.0, result, 0.01);
    }

    @Test
    public void testBelow2000NoDiscount() {

        double result =
                BillDiscount.calculateFinalAmount(1500);

        assertEquals(1500.0, result, 0.01);
    }
}