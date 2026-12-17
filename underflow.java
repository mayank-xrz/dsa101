import java.util.Stack;

public class underflow {
    public static void main(String[] args) {
         Stack<Integer> st =  new Stack<>();
        st.push(23);
        st.push(134);
        st.push(42);
        st.push(2);
        st.push(53);
        st.push(324);
        System.out.println(st);
        st.pop();
        System.out.println(st);
        st.pop();
        System.out.println(st);
        st.pop();
        System.out.println(st);
        st.pop();
        System.out.println(st);
        st.pop();
        System.out.println(st);
        st.pop();
        System.out.println(st);
        st.pop();
    }
    
}
