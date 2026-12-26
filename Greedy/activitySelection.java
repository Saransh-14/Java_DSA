import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;

public class activitySelection {
    /*
    You are given n activities with their start and end times. Select the maximum number of activities that can be 
    performed by a single person, assuming that the person can only work on a single activity at a time.
    ACTIVITIES ARE SORTED ACCORDING TO END TIME AND IF NOT THEN GO AHEAD AND DO IT.
     */

    public static void jobSequence(int[] start, int[] end){
        ArrayList<String> result = new ArrayList<>();

        //SORTING
        int[][] jobs = new int[start.length][3];
        for (int i=0; i<start.length; i++){
            jobs[i][0] = i;
            jobs[i][1] = start[i];
            jobs[i][2] = end[i];
        }
        //LAMBDA FUNCTION FOR SORTING
        Arrays.sort(jobs, Comparator.comparingDouble(o -> o[2]));

        //SELECTION
        result.add("J"+jobs[0][0]);
        int prevJob = jobs[0][0];
        for (int i=1; i<start.length; i++){
            if (jobs[i][1]>=jobs[prevJob][2]){
                result.add("J"+jobs[i][0]);
                prevJob = jobs[i][0];
            }
        }

        //PRINTING
        System.out.println("Total Jobs Selected are:- "+result.size());
        System.out.println("Namely: "+result);
    }
//MAIN
    public static void main(String[] args){
        int start[] = {1,3,0,5,8,5};
        int end[] = {2,4,6,7,9,9};

        jobSequence(start, end);
    }
}
