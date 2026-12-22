import java.util.Stack;
public class StackProbs3 {
//PUSHING AT THE BOTTOM OF THE STACK
    public static void pushBottom(int data, Stack<Integer> s){
        if (s.isEmpty()){
            s.push(data);
            return;
        }
        int top = s.pop();
        pushBottom(data, s);
        s.push(top);

    }

//REVERSING A STACK WITHOUT USING ANOTHER STACK OR ANY OTHER MEMORY
    public static void reverseStack(Stack<Integer> s){
        if (s.isEmpty()) return;
        int top = s.pop();
        reverseStack(s);
        pushBottom(top, s);
    }

//DETECTING DUPLICATE PARANTHESES IN AN EXPRESSION
    public static boolean isDupe(String str){
        if (str.length()==0) return false;
        Stack<Character> s = new Stack<>();
        for (int i=0; i<str.length(); i++){
            char curr = str.charAt(i);

            if (curr==')'){
                int count = 0;
                while(s.peek()!='('){
                    s.pop();
                    count++;
                }
                if (count<1) return true;
                else s.pop();
            }

            else s.push(curr);
        }
        return false;
    }

    public static void main(String[] args){
        // Stack<Integer> s = new Stack<>();
        // s.push(1);
        // s.push(2);
        // s.push(3);
        // s.push(4);
        // s.push(6);

        // reverseStack(s);
        // while(!s.isEmpty()){
        //     System.out.println(s.pop());
        // }

        String str_true = "(a-b)";
        String str_false = "((a-b))";

        System.out.println(isDupe(str_true));
        System.out.println(isDupe(str_false));
        

    }
}
