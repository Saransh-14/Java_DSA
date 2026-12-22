import java.util.ArrayList;
public class Implementation {
//USING ARRAYLIST
    static class Stack_a{
        static ArrayList<Integer> list;

        public Stack_a(){
            list = new ArrayList<>();
        }

        public boolean isEmpty(){
            return list.size() ==0;
        }

        public void push(int data){
            list.add(data);
        }

        public int pop(){
            if (isEmpty()) return -1;
            int top = list.get(list.size()-1);
            list.remove(list.size()-1);
            return top;
        }

        public int peek(){
            if (isEmpty()) return -1;
            int top = list.get(list.size()-1);
            return top;
        }
    }

//USING LINKED LIST 
    static class Node{
        int data;
        Node next;

        Node(int data){
            this.data = data;
            this.next = null;
        }
    }

    static class Stack_l{
        static Node head = null;

        public boolean isEmpty(){
            return head==null;
        }

        public void push(int data){
            Node newNode = new Node(data);
            if (isEmpty()) {
                head = newNode;
                return;
            }
            newNode.next = head;
            head = newNode;
        }

        public int pop(){
            if (isEmpty()) return -1;
            int top = head.data;
            head = head.next;
            return top;
        }

        public int peek(){
            if (isEmpty()) return -1;
            return head.data;
        }

    }

    public static void main(String[] args){
        Stack_l s = new Stack_l();
        s.push(4);
        s.push(2);
        s.push(1);
        s.push(3);

        System.out.println(s.isEmpty());
        while(!s.isEmpty()){
            int item = s.pop();
            System.out.println(item+" "+s.peek());
        }
        System.out.println(s.isEmpty());
    }
    
}
