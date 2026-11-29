
package misc;

import miscellaneous.countgoodnumber1922.CountGoodNumber;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class GoodNumber1922Testing {

    CountGoodNumber goodNumber = new CountGoodNumber();

    @Test
    public void testCase1() {
        assertEquals(5, goodNumber.countGoodNumbers(1));
    }

    @Test
    public void testCase2() {
        assertEquals(400, goodNumber.countGoodNumbers(4));
    }

    @Test
    public void testCase3() {
        assertEquals(2000, goodNumber.countGoodNumbers(5));
    }

    @Test
    public void testCase4() {
        assertEquals(564908303, goodNumber.countGoodNumbers(50));
    }
}
