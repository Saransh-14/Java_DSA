// package Java_DSA.ArrayLists;
import java.util.ArrayList;

public class Basics {

    //PRINTING REVERSE OF AN ARRAYLIST
    public static void printReverse(ArrayList<Integer> list){
        for (int i=list.size()-1; i>=0; i--){
            System.out.print(list.get(i));
        }
    }
    
    //FINDING MAXIMUM ELEMENT IN AN ARRAYLIST
    public static int findMax(ArrayList<Integer> list){
        int max = Integer.MIN_VALUE;
        for (int i=list.size()-1; i>=0; i--){
            if (list.get(i)>max){
                max = list.get(i);
            }
        }
        return max;
    }

    //SWAPPING TWO NUMBERS IN AN ARRAYLIST
    public static void swap(ArrayList<Integer> list, int idx1, int idx2) {
        System.out.println("list before swapping: "+list);
        //BITWISE SWAPPING OPERATION
        list.set(idx1, list.get(idx1)^list.get(idx2));
        list.set(idx2, list.get(idx1)^list.get(idx2));
        list.set(idx1, list.get(idx1)^list.get(idx2));
        System.out.println("list after swapping: "+list);
    }


    public static void main(String[] args){
        ArrayList<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(3);
        list.add(2);
        list.add(6);
        list.add(8);
        list.add(5);
    
        // printReverse(list);
        // System.out.println(findMax(list));
        swap(list, 0, 5);
    }
}

