package day13;

class over{
    int age;
    String name;
    String col;

    public over(String a, String b, int c) {
    name = a;
    col =b;
    age = c;
    }

    public over(String a, int b) {
        name = a;
        age = b;
    }
    over(int a){
        age = a;
    }
void display(){
    System.out.println("Name :"+name);
    System.out.println("Age :"+age);
    System.out.println("Col :"+col);
}
    
}

public class constructoroverloading {
    public static void main(String[] args) {
        over z = new over(45);
        over y = new over("Saran", "NGP", 19);
        over x = new over("Saran",19);
        x.display();
        y.display();
        z.display();
    }
}
