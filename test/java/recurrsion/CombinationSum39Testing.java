package recurrsion;

import org.junit.Test;
import static org.junit.Assert.assertEquals;

import java.util.Arrays;
import java.util.List;

import recursion.combinationsum39.CombinationSum;

public class CombinationSum39Testing {

    CombinationSum combinationSum = new CombinationSum();

    @Test
    public void testCombinationSum1() {
        int[] candidates = {2, 3, 6, 7};

        List<List<Integer>> expected = Arrays.asList(
                Arrays.asList(2, 2, 3),
                Arrays.asList(7)
        );

        assertEquals(expected, combinationSum.combinationSum(candidates, 7));
    }

    @Test
    public void testCombinationSum2() {
        int[] candidates = {2, 3, 5};

        List<List<Integer>> expected = Arrays.asList(
                Arrays.asList(2, 2, 2, 2),
                Arrays.asList(2,3,3),
                Arrays.asList(3,5)
        );

        assertEquals(expected, combinationSum.combinationSum(candidates, 8));
    }

    @Test
    public void testCombinationSum3() {
        int[] candidates = {2};

        List<List<Integer>> expected = Arrays.asList(
                Arrays.asList(2, 2, 2)
        );

        assertEquals(expected, combinationSum.combinationSum(candidates, 6));
    }

    @Test
    public void testCombinationSum4() {
        int[] candidates = {2, 3};

        List<List<Integer>> expected = Arrays.asList();

        assertEquals(expected, combinationSum.combinationSum(candidates, 1));
    }
}