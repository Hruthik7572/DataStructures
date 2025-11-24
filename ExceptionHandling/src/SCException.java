public class SCException {
    public static void main(String[] args) {
        Stack st = new Stack();
        try{
            st.push(15);
            st.push(20);
            st.push(25);
            st.push(30);
            st.push(35);
            st.push(45);
        } catch (StackOverFlow s) {
            System.out.println(s);
        }
        try{
            st.pop();
        }
        catch (StackUnderFlow s){
            System.out.println(s);
        }

    }
}
