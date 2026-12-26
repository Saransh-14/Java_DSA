import java.util.Stack;

public class QueueImplementation {
//USING ARRAY
    static class Queue_a{
        static int arr[];
        static int size;
        static int rear;

        Queue_a(int n){
            arr = new int[n];
            size = n;
            rear = -1;
        }

        public boolean isEmpty(){
            return rear == -1;
        }

        public void add(int data){
            if (rear==size-1){
                System.out.println("queue is full");
                return;
            }
            rear++;
            arr[rear] = data;
        }

        public int remove(){
            if (isEmpty()){
                System.out.println("queue is empty");
                return -1;
            }
            int front = arr[0];
            for (int i=1; i<=rear; i++){
                arr[i-1] = arr[i];
            }
            rear--;
            return front;
        }

        public int peek(){
            if (isEmpty()){
                System.out.println("queue is empty");
                return -1;
            }
            int front = arr[0];
            return front;

        }
    }

//USING LINKED LIST
    static class Node{
        int data;
        Node next;

        public Node(int data){
            this.data = data;
            this.next = null;
        }
    }
    static class Queue_l{
        static Node head = null;
        static Node tail = null;

        public boolean isEmpty(){
            return head==null && tail==null;
        }

        public void add(int data){
            Node newNode = new Node(data);
            if (isEmpty()){
                head = tail = newNode;
                return;
            }
            tail.next = newNode;
            tail = newNode;
        }

        public int remove(){
            if (isEmpty()){
                System.out.println("Queue is empty!!");
                return -1;
            }
            int front = head.data;
            if (head==tail){
                head = tail = null;
            }else{
                head = head.next;
            }
            return front;
        }

        public int peek(){
            if (isEmpty()){
                System.out.println("Queue is empty!!");
                return -1;
            }
            return head.data;
        }

    }

//USING TWO STACKS
    static class Queue_s{
        static Stack<Integer> s1;
        static Stack<Integer> s2;

        Queue_s(){
            s1 = new Stack<>();
            s2 = new Stack<>();
        }

        public boolean isEmpty(){
            return s1.isEmpty();
        }

        public void add(int data){
            while(!s1.isEmpty()){
                s2.push(s1.pop());
            }
            s1.push(data);
            while(!s2.isEmpty()){
                s1.push(s2.pop());
            }
        }

        public int remove(){
            if (s1.isEmpty()){
                System.out.println("Queue is empty!!");
                return -1;
            }
            return s1.pop();
        }

        public int peek(){
            if (s1.isEmpty()){
                System.out.println("Queue is Empty!!");
                return -1;
            }
            return s1.peek();
        }
    }

//MAIN
    public static void main(String[] args){
        Queue_s q = new Queue_s();

        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);
        q.add(6);

        System.out.println(q.isEmpty());
        while(!q.isEmpty()){
            System.out.println(q.peek());
            q.remove();
        }
        System.out.println(q.isEmpty());
    }
    
}
