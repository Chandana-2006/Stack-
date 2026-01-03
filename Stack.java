class Stack {
    int top = -1;
    int[] s = new int[5];
    void push(int x) {
        if (top == 4) return;
        s[++top] = x;
    }
    void pop() {
        if (top == -1) return;
        top--;
    }
    void display() {
        for (int i = 0; i <= top; i++)
            System.out.print(s[i] + " ");
    }
    public static void main(String[] args) {
        Stack st = new Stack();
        st.push(10);
        st.push(20);
        st.display();
    }
}
