package day13;
/// without parameter it return ahh default number given in constructor

public class constructor {
    public static void main(String[] args) {
        student1 s= new student1();
        s.display();
}
}
class student1{
    int a;
    int b;
    String name;

    student1() {
        a=10;
        b=20;
        name ="Saran";
    }
    void display(){
        System.out.println(name+" "+a+" "+b);
    }
}
