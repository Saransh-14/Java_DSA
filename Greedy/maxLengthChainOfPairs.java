import java.util.Arrays;
import java.util.Comparator;

public class maxLengthChainOfPairs {
    /*
     * PROBLEM:
     * You are given n pairs of numbers. In every pair, the first number is smaller
     * than the
     * second Number. A pair (c, d) can come after pair (a, b) if b<c
     * Find the longest chain that can be formed using a given set of pairs.
     */

    /*
     * APPROACH:
     * We will sort the pairs on the basis of decreasing order of the second element
     * in every pair.
     * then select the pair accordingly starting from the first pair.
     */

    public static int calulateChainLength(int[][] pairs) {
        Arrays.sort(pairs, Comparator.comparingInt(o -> o[1]));
        int chainLength = 1;
        int chainEnd = pairs[0][1];
        for (int i = 1; i < pairs.length; i++) {
            if (pairs[i][0] > chainEnd) {
                chainLength++;
                chainEnd = pairs[i][1];
            }
        }
        return chainLength;
    }

    public static void main(String[] args) {
        int[][] pairs = { { 5, 24 }, { 39, 60 }, { 5, 28 }, { 27, 40 }, { 50, 90 } };
        System.out.println(calulateChainLength(pairs));
    }

}
