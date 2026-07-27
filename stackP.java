class stackP{
    public static void main(String args[]){

    }
}
class demo{
    int s[]={3,7,8,1,2};
    int top=s.len();
    void pop(){
        top--;

    }
    void display(){
        for(int i=0;i<=top;i++){
            System.out.println("Stack Elements=",+s[i]);
        }
    }

}