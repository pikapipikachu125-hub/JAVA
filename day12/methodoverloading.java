package day12;

public class methodoverloading {
    static int display(int a,int b){
        return a+b;
    }
    static double display(int a, int b, int c){
                return a+b+c;
    }
    
    

public static void main(String[]args){
   System.out.println(display(10,20));
   System.out.println(display(20,20,70));
}
}