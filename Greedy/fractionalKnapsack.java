import java.util.Arrays;
import java.util.Comparator;
public class fractionalKnapsack {
    /*Given the weights and values of N items, put these items in a knapsack of    
    capacity W to get the maximum total value in the knapsack.    
    */

    public static int fracKnapsack(int[] value, int[] weights, int w){
        //CALCULATION VALUE TO WEIGHT RATIO
        float[] ratio = new float[value.length];
        for (int i=0; i<value.length; i++){
            ratio[i] = value[i]/weights[i];
        }

        //SORTING THE ITEMS ON THE BASIS OF DECREASING RATIO
        double[][] items = new double[value.length][2];
        for (int i=0; i<value.length; i++){
            items[i][0] = i;
            items[i][1] = ratio[i];
        }
        Arrays.sort(items, Comparator.comparingDouble(o->o[1]));

        int capacity = w;
        int finalProfit = 0;
        for (int i=ratio.length-1; i>=0; i--){
            int idx = (int)items[i][0];
            if (weights[idx]<=capacity){
                capacity -= weights[idx];
                finalProfit += value[idx];
            }else{
                finalProfit += (ratio[idx]*capacity);
                capacity = 0;
                break;
            }

        }
        return finalProfit;
    }

    public static void main(String[] args){
        int[] value = {60, 100, 120};
        int[] wights = {10, 20, 30};
        int w = 50;

        System.out.println(fracKnapsack(value, wights, w));
    }
    }   
