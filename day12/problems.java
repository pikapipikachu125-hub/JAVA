package day12;

public class problems {
    
    static int area(int a) {
        return (a*a);
    }
static double area2(int l, int b) {
    return(l*b);
}
static double area3(int r){
    return(3.14*r*r);
    
}
static double area4(int b, int h){
    return (0.5*b*h);    
}
static int max1(int a , int b){
    if (a>b){
        return a;
    }else {
        return b;
    }
}
static int max1(int a, int b, int c) {
    if ((a>b) && (a>c)){
        return a;
    }else if (b>c){
        return b;
    }else{
        return c;
    }
}
static double vol(int a) {
    return (a*a*a);
    
}static double vol(int l , int b, int h) {
    return (b*h*l);
    
}
static String details(String name , String col) {
    return (name +" "+col);
}
static String details(String name, String col, String dept) {
    return (name +" "+col+" "+dept);
}
static double si(int principle, double rate,int time) {
    return((principle*rate*time)/100);
}
static double  SI(double principle, double rate,int time) {
    return ((principle*rate*time)/100);
}
static String covertsString(int a) {
    return String.valueOf(a);
}
static String coveString(double b) {
    return String.valueOf(b);
}
public static void main(String[] args) {
    System.out.println("Area of Square :"+ area(4));
    System.out.println("Area of circle :"+area3(4));
    System.out.println("Area of Rectangle :"+area2(3,5));
    System.out.println("Area of Triangle: "+ area4 (5, 3));
    System.out.println("Area of max of two :"+max1(20,50));
    System.out.println("Area of max of three: "+max1(10, 20, 50));
    System.out.println("Vol of cube: "+vol(5));
    System.out.println("Vol of cuboid: "+vol(4,5, 7));
    System.out.println("Student Details :"+details("Saran", "Dr.NGP"));
    System.out.println("Student Details : "+details("Saran", "DR.NGP", "ECE"));
    System.out.println("SI: "+si(10000, 10, 12));
    System.out.println("SI: "+SI(102000.50,100, 24));
    System.out.println("The String Value in int :"+covertsString(50));
    System.out.println("The String Value in decimal :"+coveString(45.45));
}
}
