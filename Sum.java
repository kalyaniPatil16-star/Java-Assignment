import java.util.*;
class Sum{
   public static void main(String args[]){
      Scanner sc = new Scanner(System.in);
   //      int num = sc.nextInt();
         int n= Sum(Integer.parseInt(args[0]));  
           System.out.println("SUM OF NUM IS :"+n);
         
    }
     
    public static int Sum(int n){
    int sum=0;
       for(int i=1 ;i<=n;i++){
           sum=sum+i;
        }
    
     return sum;
      }
}
