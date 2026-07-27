class op {

    int top = -1;
    int n = 5;
    int sta[] = new int[n];

    void push(int x) {

        if (top == n - 1) {
            System.out.println("Stack Overflow");
        } else {
            sta[++top] = x;
        }
    }

    void pop() {

        if (top == -1) {
            System.out.println("Stack Underflow");
        } else {
            System.out.println("Popped element is " + sta[top--]);
        }
    }

    void display() {

        if (top == -1) {
            System.out.println("Stack is Empty");
        } else {

            System.out.println("Stack elements are:");

            for (int i = top; i >= 0; i--) {
                System.out.println(sta[i]);
            }
        }
    }
}

public class st {

    public static void main(String args[]) {

        op s = new op();

        s.push(4);
        s.push(7);
        s.push(1);
        s.push(5);
        s.push(78);

        s.display();

        s.pop();
        

        s.display();
    }
}