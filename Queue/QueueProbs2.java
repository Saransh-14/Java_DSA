import java.util.Queue;
import java.util.LinkedList;

public class QueueProbs2 {
    // IMPLEMENTING STACK USING TWO QUEUES
    static class staQue {
        Queue<Integer> q1;
        Queue<Integer> q2;

        staQue() {
            q1 = new LinkedList<>();
            q2 = new LinkedList<>();
        }

        public boolean isEmpty() {
            return q1.isEmpty() && q2.isEmpty();
        }

        public void push(int data) {
            if (q1.isEmpty()) {
                q2.add(data);
            } else {
                q1.add(data);
            }
        }

        public int pop() {
            if (isEmpty()) {
                System.out.println("Stack is empty");
                return -1;
            }

            int top = -1;
            if (!q1.isEmpty()) {
                while (!q1.isEmpty()) {
                    top = q1.remove();
                    if (q1.isEmpty()) {
                        break;
                    }
                    q2.add(top);
                }
            } else {
                while (!q2.isEmpty()) {
                    top = q2.remove();
                    if (q2.isEmpty()) {
                        break;
                    }
                    q1.add(top);
                }
            }
            return top;
        }

        public int peek() {
            if (isEmpty()) {
                System.out.println("Stack is empty");
                return -1;
            }

            int top = -1;
            if (!q1.isEmpty()) {
                while (!q1.isEmpty()) {
                    top = q1.remove();
                    q2.add(top);
                }
            } else {
                while (!q2.isEmpty()) {
                    top = q2.remove();
                    q1.add(top);
                }
            }
            return top;
        }
    }

//MAIN
    public static void main(String[] args){
        staQue s = new staQue();
        s.push(1);
        s.push(2);
        s.push(3);
        s.push(4);
        s.push(5);

        System.out.println(s.isEmpty());
        while(!s.isEmpty()){
            System.out.println(s.pop());
        }
        System.out.println(s.isEmpty());
    }

}
