import java.util.Stack;

public class arrayStack{
    public static void main(String[] args) {
         Stack<Integer> st =  new Stack<>();
        st.push(23);
        st.push(134);
        st.push(42);
        st.push(2);
        st.push(53);
        st.push(324);
        int[] arr = new int[st.size()];
        int n = st.size();

        for (int i = n-1 ; i>=0 ; i-- ){
            arr[i] = st.pop(); 


        }
        for(int i = 0 ; i < n ; i++){
            System.out.print(arr[i]+ " ");
            st.push(arr[i]);
            
        }
        System.out.println();
        System.out.println(st);

    }
}