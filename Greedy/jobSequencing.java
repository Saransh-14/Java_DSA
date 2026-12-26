import java.util.ArrayList;
import java.util.Arrays;
// import java.util.Collections;
public class jobSequencing {
    /*
     * PROBLEM:
     * Given an array of jobs where every job has a deadline and a profit if the job
     * is finished
     * before the deadline. It is also given that every job takes a single unit of
     * time, so the
     * minimum possible deadline for any job is 1. Maximize the total profit if only
     * one job
     * can be scheduled at a time.
     */

    /*
     * APPROACH:
     * Since the time required to complete every job is 1 therefore, in order to
     * maximize the profit we
     * will be required to pick the jobs with maximum profit at every point of time.
     * To achieve this goal we need to sort the jobs in descending order of profit.
     */

    //CREATING A JOB CLASS
    static class job {
        int deadline;
        int profit;
        char name;

        public job(int deadline, int profit, char name) {
            this.deadline = deadline;
            this.name = name;
            this.profit = profit;
        }
    }
    //FUNCTION USED TO SEQUENCE JOBS
    public static ArrayList<Character> sequenceJob(int[][] jobInfo) {
        //CREATING A JOB CLASS ARRAY FROM THE 2D ARRAY PROVIDED CONTAINING THE JOB INFO
        job[] jobs = new job[jobInfo.length];
        for (int i = 0; i < jobInfo.length; i++) {
            jobs[i] = new job(jobInfo[i][0], jobInfo[i][1], (char) ('A' + i));
        }

        //SORTING THE JOBS IN DESCENDING ORDER OF PROFIT
        Arrays.sort(jobs, (obj1, obj2) -> obj2.profit-obj1.profit);

        //SEQUENCING 
        ArrayList<Character> result = new ArrayList<>();
        int time = 0;
        for (int i=0; i<jobs.length; i++){
            job currJob = jobs[i];
            if (currJob.deadline > time){
                time++;
                result.add(currJob.name);
            }
        }

        return result;

    }

    public static void main(String[] args) {
        int[][] jobInfo = { { 4, 20 }, { 1, 10 }, { 1, 40 }, { 1, 30 } };

        System.out.println(sequenceJob(jobInfo));

    }
}
