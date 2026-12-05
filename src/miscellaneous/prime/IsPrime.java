package miscellaneous.prime;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class IsPrime {

    public static void main(String[] args) {
        System.out.println(isprime(4));
        System.out.println(primeFactor(60));
        System.out.println(countPrimes(17));
    }

    public static boolean isprime(int n)
    {
        if(n==1||n==0)return false;
        for(int i=2;i*i <= n; i++)
        {
            if(n%i==0) return false;
        }
        return true;
    }

    public static List<Integer> primeFactor(int n)
    {
        List<Integer> lis = new ArrayList<>();
        for(int i=2;i*i<=n;i++)
        {
            while(n%i==0) {
                lis.add(i);
                n = n / i;
            }
        }
        if(n>1) lis.add(n);
        return  lis;
    }

    private static int countPrimes(int n)
    {
        int[] blackBox = new int[n+1];
        Arrays.fill(blackBox,1);
        blackBox[0]=0;
        blackBox[1] = 0;
        int count = 0;
        for(int i = 2;i*i<=n;i++)
        {
            if(blackBox[i] == 1) {
                for (int j = i * i; j <= n; j += i)
                    blackBox[j] = 0;
            }
        }
        for(int i : blackBox)
            if(i==1) count++;
        return count;
    }



}
