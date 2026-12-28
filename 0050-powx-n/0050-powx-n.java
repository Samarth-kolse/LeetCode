import java.util.*;

class Solution {
    public double myPow(double x, int n) {
        long exp = n;
        if (exp < 0) {
            // x = 1.0 / x;
            exp = -exp;
        }
        double ans = power(x, exp);

        if(n<0){
            return 1.0/ans;
        }

        return ans;

    }

    private double power(double x, long power) {
        if (power == 0) return 1.0;
        // double 
        if (power % 2 == 0) {
            return power(x*x,power/2);
        } else {
            return x*power(x,power-1);
        }
    }
}