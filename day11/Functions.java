package day11;
//import java.util.*;
public class Functions {
    static void welcome(){  //static because we need to call this functions without creating an object
        System.out.println("Welcome to java");
    }
    static int add(int a,int b){
        return a+b;

    }
    
    public static void main(String[] args) {
        welcome();
        System.out.println(add(10,20)); // or int x = add(5,10) then we can print the variable x
        
    }
    
}// method 2

/*public class Functions {
    static void welcome(){
        System.out.println("Welcome to Java");
    }

    static void name(String s, String e, String t){
        System.out.println("Name: "+s);
        System.out.println("Class : "+e);
        System.out.println("Department: "+t);
    }
    static void numbers (){
        for (int i= 0;i<=10;i++){
            System.out.print(i);
        }
    }
    static void multiple(int m){
        for (int i=1;i<=10;i++){
            System.out.println(m+"X"+i+" = "+(m*i));
        }
    }
    static void even(){
        for (int i=1;i<=50;i++){
            if (i%2==0){
                System.out.print(i+" ");
            }
        }
    }
    static void square(){
        for (int i =1;i<=50;i++){
            System.out.print(i*i);
        }
    }
    public static void main(String[] args) {
        welcome();
        Scanner d= new Scanner (System.in);
    String s = d.next();
        String e = d.next();
    String t = d.next();
    name(s,e,t);
        numbers();
    int m = d.nextInt();
    multiple(m);
    even();
        square();
    }
}*/

