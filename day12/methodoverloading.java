package day12;

public class methodoverloading {
    static int display(int a,int b){
        return a+b;
    }
    static double display(int a, int b, int c){
                return a+b+c;
    }
    static void differparamater(String name, int a, double c) {
        System.out.println(name +" "+a+" "+c);
    }
    static void differalignment(int a, double b, String c){
        System.out.println(a+" "+b+" "+c);
    }
    

public static void main(String[]args){
System.out.println(display(10,20));
System.out.println(display(20,20,70));
differparamater("saran", 70, 90.99);
differalignment(45,45.2,"Saran");
}
}