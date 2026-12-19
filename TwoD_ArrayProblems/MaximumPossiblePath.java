//n! / r! (n-r)! 
    
package TwoD_ArrayProblems;

public class MaximumPossiblePath {
    
    public int uniquePaths(int m, int n) {

        int N = m + n - 2;

        int r = Math.min(m - 1, n - 1);

        long result = 1;

        for (int i = 1; i <= r; i++) {
            result = result * (N - r + i) / i;
        }

        return (int) result;
    }

}

// brute force approach can be to calcule factorial of numerator till the maximum of denominator
// then calculate the minimum denominator divide them and then you got your answer
