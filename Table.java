import java.util.*;
class Table{
   public static void main(String args[]){
     Scanner sc = new Scanner(System.in);
     System.out.println("Enter Num ");
     int num =sc.nextInt();
     printTable(num);   
} 

public static void printTable(int num){
   for(int i=1 ; i<=10 ;i++){
     System.out.println(num +" x "+ i +" = "+(num*i));
    }
}

}