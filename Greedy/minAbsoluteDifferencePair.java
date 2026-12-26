import java.util.Arrays;
public class minAbsoluteDifferencePair {
    /*PROBLEM:
    Given Two arrays A and B of equal length n. Pair each element of Array A to an element in array B, 
    such that the sum S of absolute differences of all the pairs is minimum.
    */

    /*APPROACH:
    To get the minimum final sum of all absolute difference pairs.
    we will require each pair difference to be minimum. To achieve minimum possible difference for all pairs
    of element in A and B we need to pair the smallest element in A to the smallest element in B and like wise
    proceed till the end of the arrays, i.e we will be required to sort both the array in order the achieve the 
    desired solution.    
    */

    public static int minFinalSum(int[] a, int[] b){
        Arrays.sort(a);
        Arrays.sort(b);
        int finalSum = 0;
        for (int i=0; i<a.length; i++){
            finalSum += Math.abs(a[i]-b[i]);
        }
        return finalSum;
    }



    public static void main(String[] args){
        int[] A = {4,1,8,7};
        int[] B = {2,3,6,5};

        System.out.println(minFinalSum(A, B));
    }
}
