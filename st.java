class op{
    int top,n=5;
    int st[]=new int[n];
    void push(int x){
        if(top==n-1){
            System.out.println("Stack overflow");
        }
        else{
            st[++top]=x;

        }

    }
    void peek(){
        if(top==-1){
            System.out.println("Stack is empty");
        }
        else{
            System.out.println("Top element is "+st[top]);
        }
    }
    void pop(){
        if(top==-1){
            System.out.println("Stack underflow");
        }
        else{
            System.out.println("Popped element is "+st[top--]);
        }
    }
    void display(){
        if(top==-1){
            System.out.println("Stack is empty");
        }
        else{
            System.out.println("Stack elements are:");
            for(int i=top;i>=0;i--){
                System.out.println(st[i]);
            }
        }
    }
}
class st{
    public static void main(String args[]){
        op s=new op();
        s.push(10);
        s.push(20);
        s.push(30);
        s.push(40);
        s.push(50);
        s.peek(); 
        s.display();
        s.pop();
        s.pop();
        s.display();

    }
}