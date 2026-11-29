package miscellaneous.countgoodnumber1922;

public class CountGoodNumber {

    static final long MOD = (long)(1e9 +7);

    public int countGoodNumbers(long n) {

        long evenIndices = (n+1)/2;
        long oddIndices = n/2;

        long ans = power(5,evenIndices) * power(4,oddIndices);

        ans = ans % MOD;

        return (int)ans;
    }

    private long power(long base, long power)
    {
        long temp = 1;
        while(power!=0)
        {
            int bit = (int)power & 1;
            if(bit==1)
                temp = (temp * base) % MOD;
            base = (base * base) % MOD;
            power = power>>1;
        }
        return temp;
    }
}
