import java.util.Stack;

public class instert {
    public static void main(String[] args) {
         Stack<Integer> st =  new Stack<>();
        st.push(23);
        st.push(134);
        st.push(42);
        st.push(2);
        st.push(53);
        st.push(324);

        int idx = 3 ;
        int x = 5 ; 
        Stack<Integer> temp = new Stack<>();
        while(st.size() > idx){
            temp.push(st.pop());
        }
        st.push(x);

        while(temp.size()> 0){
            st.push(temp.pop());
        }
        System.out.println(st);

    }
    
}
