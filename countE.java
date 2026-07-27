class countE{
    public static void main(String args[]){
        int arr[]={3,7,5,6,9,2,8,18,40};
        int count=0;
        int odcount=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]%2==0){
            
                count++;
            }
            else{
                odcount++;
            }
        }
        System.out.println("Even number in array:" +count);
        System.out.println("Odd numbers in array:" +odcount);
    }
}