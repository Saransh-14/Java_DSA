import java.util.Arrays;
import java.util.ArrayList;

public class coinChange {
    /*PROBLEM:
    We are given an infinite supply of denominations like [1, 2, 5, 10, 20, 50, 100, 500, 2000].
    Find minimum number of coins/notes needed to make the change of a value V.    
    */

    /*APPROACH:
    To get the minimum number of coins required to make the change of the given value we 
    will be required to select the maximum valued coin who's value is less than or equal to the value of 
    change required to make.
    By following this step repeatedly we will eventually reach a global optimal solution of minimum number of 
    required notes.
    */

    public static ArrayList<Integer> calculateCoinCount(int v, int[] denominations){
        Arrays.sort(denominations);
        ArrayList<Integer> result = new ArrayList<>();
        // int coinCount=0;
        int changeLeft = v;
        for (int i=denominations.length-1; i>=0; i--){
            if (denominations[i] <= changeLeft){
                int count = changeLeft/denominations[i];
                changeLeft -= denominations[i]*count;
                while(count>0){
                    result.add(denominations[i]);
                    count--;
                }
            }
            if (changeLeft==0) break;
        }

        return result;
    }

    public static void main(String[] args){
        int v = 1059;
        int[] coins = {1, 2, 5, 10, 20, 50, 100, 500, 2000};
        System.out.println(calculateCoinCount(v, coins));
    }
}
