public class Stack {
    int size;
    int top = -1;
    int[] arr;

    public void push(int x) throws StackOverFlow{
        if(top == -1)
            throw new StackOverFlow();
            top ++;
            arr[top] = x;

    }
    public int pop() throws StackUnderFlow{
        int x = -1;
        if (top == -1)
            throw new StackUnderFlow();
            top --;
        return x;
    }
}
