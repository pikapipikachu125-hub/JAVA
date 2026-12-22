package day11;
import java.util.*;
public class Functionspractice {
    static void multiplication(int a){
        for(int i=1;i<=10;i++){
            System.out.println(a+"x"+i+"="+a*i);       
         }
    }
    
    static void even(int a,int b){
        System.out.print("Even numbers are ");
        for(int i=a;i<=b;i++){
            if(i%2==0){
                System.out.print(i+" ");          
            }     
         }
               }
    static void square(int a,int b){
        System.out.print("Square numbers are ");
       for(int i=a;i<=b;i++){
          System.out.print((i*i)+" " );
       }
          
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter table number");
        int a = in.nextInt();
        multiplication(a);
        even(1,50);
        System.out.println();
        square(1,10);      
        in.close();
    }
    
}
