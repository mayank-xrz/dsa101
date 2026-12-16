import java.util.Stack;

public class stack{
    public static void main(String[] args) {
        Stack<Integer> st =  new Stack<>();
        st.push(23);
        st.push(134);
        st.push(42);
        st.push(2);
        st.push(53);
        st.push(324);

        System.out.println(st.peek());
        System.out.println(st);
        st.pop();
        System.out.println(st);
        int z = st.size();

        System.out.println(z);

        // while(st.size() > 4){
        //     st.pop();
        // }
        // System.out.println(st.peek());

          
    }
}