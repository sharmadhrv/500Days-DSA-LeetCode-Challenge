package binarysearchtree.kthmissingpositive1539;

public class MissingPositive {

    public int findKthPositive(int[] arr, int k) {

        for(int i : arr)
        {
            if(i<k)
                k= k-1;
        }
        return k;
    }
}
