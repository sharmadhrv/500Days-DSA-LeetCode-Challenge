package recursion.mcolouingnodes;

import java.util.ArrayList;

public class MColouring {

    public boolean graphColoring(ArrayList<ArrayList<Integer>> adj, int m) {

        int[] color = new int[adj.size()];
        return backtrack(0, adj, color, m);
    }

    private boolean backtrack(int node, ArrayList<ArrayList<Integer>> adj, int[] color, int m)
    {
        if(node == adj.size())
        {
            return true;
        }

        for(int c =1;c<=m;c++)
        {
            if(isSafe(node,adj,color,c))
            {
                color[node] = c;
                if(backtrack(node+1,adj,color,m))
                    return true;

                color[node] = 0;
            }
        }
        return false;
    }

    private boolean isSafe(int node, ArrayList<ArrayList<Integer>> adj, int[] color, int c )
    {
        for(int n : adj.get(node))
        {
            if(color[n]==c)
                return false;
        }
        return true;
    }
}
