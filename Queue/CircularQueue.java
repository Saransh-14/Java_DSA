public class CircularQueue{
    static int arr[];
    static int size;
    static int rear;
    static int front;

    CircularQueue(int n){
        arr = new int[n];
        size = n;
        rear = -1;
        front = -1;
    }

    public boolean isEmpty(){
        return rear==-1 && front==-1;
    }

    public boolean isFull(){
        return front == (rear+1)%size;
    }

    public void add(int data){
        if (isFull()){
            System.out.println("queue is full");
            return;
        }
        if (front==-1) front=0;
        rear = (rear+1)%size;
        arr[rear] = data;
    }

    public int remove(){
        if (isEmpty()){
            System.out.println("queue is empty");
            return -1;
        }
        if (front==rear){
            int result = arr[front];
            front = rear = -1;
            return result;
        }
        int data = arr[front];
        front = (front+1)%size;
        return data;
    }

    public int peek(){
        if (isEmpty()){
            System.out.println("queue is empty");
            return -1;
        }
        int result = arr[front];
        return result;
    }

        public static void main(String[] args){
        CircularQueue q = new CircularQueue(6);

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