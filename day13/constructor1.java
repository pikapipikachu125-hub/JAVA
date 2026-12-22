package day13;
// with parameter it call the contructor and excutes repeatly
class stu{
    int age ;
    String name ;
    String dept;

    stu(int a,String n, String d) {
        age = a;
        name =n;
        dept = d;
    }
void display(){
    System.out.println(name+" "+age+" "+dept);
}
    
}
public class constructor1 {
    public static void main(String[] args) {
        stu n = new stu(19, "Saran", "ECE");
        stu n1 = new stu(18, "Siva", "ECE");
        stu n2 = new stu(19, "Syed", "ECE");
        n.display();
        n1.display();
        n2.display();
    }
}
