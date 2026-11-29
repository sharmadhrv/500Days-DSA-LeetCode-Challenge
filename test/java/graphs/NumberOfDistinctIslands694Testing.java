package graphs;

import graphs.numberofdistinctisland694.DistinctIslands;
import org.junit.Test;

import static org.junit.Assert.assertEquals;


public class NumberOfDistinctIslands694Testing {

    DistinctIslands distinctIslands = new DistinctIslands();

    @Test
    public void testDistinctIslands1() {

        int[][] grid = {
                {1, 1, 0, 0, 0},
                {1, 0, 0, 0, 0},
                {0, 0, 0, 1, 1},
                {0, 0, 0, 1, 0}
        };
        assertEquals(1, distinctIslands.numDistinctIslands(grid));
    }

    @Test
    public void testDistinctIslands2() {

        int[][] grid = {
                {1, 1, 0},
                {1, 0, 0},
                {0, 1, 1}
        };

        assertEquals(2, distinctIslands.numDistinctIslands(grid));
    }

    @Test
    public void testNoIslands() {

        int[][] grid = {
                {0, 0, 0},
                {0, 0, 0}
        };

        assertEquals(0, distinctIslands.numDistinctIslands(grid));
    }

    @Test
    public void testSingleIsland() {

        int[][] grid = {
                {1, 1},
                {1, 1}
        };

        assertEquals(1, distinctIslands.numDistinctIslands(grid));
    }

    @Test
    public void test()
    {
        int[][] grid = {{1 , 1 , 0,  1,  1,},
                { 1  ,0,  0,  0 , 0},
                        {0  ,0 , 0,  0,  1},
                                {1  ,1  ,0,  1,  1}};

        assertEquals(3,distinctIslands.numDistinctIslands(grid));
    }
}

