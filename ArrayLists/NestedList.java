package Java_DSA.ArrayLists;
import java.util.ArrayList;

public class NestedList {
    public static void main(String[] args){
        ArrayList<ArrayList<Integer>> mainlst = new ArrayList<>();

        ArrayList<Integer> lst1 = new ArrayList<>();
        lst1.add(1);
        lst1.add(2);
        lst1.add(3);
        
        ArrayList<Integer> lst2 = new ArrayList<>();
        lst2.add(2);
        lst2.add(4);
        lst2.add(6);

        mainlst.add(lst1);
        mainlst.add(lst2);

        //TRAVERSING THE NESTES LIST
        for (int i=0; i<mainlst.size(); i++){
            for(int j=0; j<mainlst.get(i).size(); j++){
                System.out.print(mainlst.get(i).get(j));
            }
            System.out.println();
        }
        //PRINTING THE COMPLETE NESTEST LIST AT ONCE
        System.out.println(mainlst);
    }
}
