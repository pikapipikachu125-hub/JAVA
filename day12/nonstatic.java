package day12;

public class nonstatic {
    void fun(){
        System.out.println("Java");
    }
    public static void main(String[] args) {
        nonstatic m = new nonstatic();
        m.fun();
    }
}
