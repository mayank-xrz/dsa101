 public class arrayInStack{
    public static class Stack{

        int [] arr = new int[5];
        private int idx = 0;
        void push(int x){
            if(isFull()){
                System.out.println("Stack is full");
                return;
            }
            arr[idx] = x;
            idx++;
        }

        int peek(){
            if (idx == 0) {
                System.out.println("Stack is empty");
                return -1;

            }

            return arr[idx-1];
        }
        int pop(){
               if (idx == 0) {
                System.out.println("Stack is empty");
                return -1;
            }
            int top = arr[idx-1];
            arr[idx-1] = 0;
            idx--;
            return top;

        }
        void Display() {
            for(int i = 0 ; i < idx ; i ++){
                System.out.print(arr[i]);
            }
            System.out.println();
        }
        int size(){
            return idx;
        }
        boolean isFull(){
            if(idx==arr.length) return true;
            else
                return false;
        }

    }
    public static void main(String[] args) {
        Stack st = new Stack();
        st.push(5);
        st.push(2);
        st.push(4);
        st.Display();
        System.out.println(st.size());
        System.out.println(st.pop());
        System.out.println(st.peek());
        // System.out.println(st.Display());
        st.Display();
        System.out.println(st.size());
    }

 }