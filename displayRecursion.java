import java.util.Stack;

public class displayRecursion {

    public static void rerr(Stack <Integer> st){
        if(st.size()==0) return;
        int top = st.pop();
        System.out.print(top + " ");
        rerr(st);
        System.out.println();
         System.out.print(top + " ");
        st.push(top);
    }
    public static void main(String[] args) {
         Stack<Integer> st =  new Stack<>();
        st.push(23);
        st.push(134);
        st.push(42);
        st.push(2);
        st.push(53);
        st.push(324);
        System.out.print(st+ " ");
        rerr(st);
        
    }
    
}
