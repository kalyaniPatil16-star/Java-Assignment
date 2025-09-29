import java.util.*;

class FactNumber{

public static void main(String[] args){
     Scanner sc=new Scanner(System.in);
     System.out.println("enter the number:");
     int n= sc.nextInt();
    // int result = Factorial(n);
    FactNumber obj =new FactNumber();
    int result =obj.Factorial(n);

     System.out.println("Factorial is:"+result);
}
public int Factorial(int n){

   int fact =1 ;
   for(int i=1;i<=n;i++){
    fact=fact*i;
    
}
     return fact;

}
}