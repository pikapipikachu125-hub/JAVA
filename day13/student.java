package day13;

class student1{
    String name ;
    String dept;
    int age ;
    void  display(){
        System.out.println(name+" "+dept+" "+age);
    }
}
class employee{
    int id ;
    String name ;
    int salary;
     void display(){
        System.out.println("Employee id "+id );
        System.out.println("Name : "+name);
        System.out.println("Salary :"+salary);
     }
}
class car{
    String Brand;
    String model;
    int price;

    void display(){
        System.out.println(Brand+" "+model+" "+price);
    }

}
class mobile{
    String Brand;
    String ram;
    String storage;

    void display(){
        System.out.println(Brand+" "+ram+" "+storage);
    }

}
class book{
    String title;
    String author;
    int price;
    
    void display(){
        System.out.println(title+" "+author+" "+price);
    }
}
class bankacc{
    String holder;
    int balance;
    int accno;
    
    void display(){
        System.out.println(holder+" "+accno+" "+balance);
    }
}
class product{
    String product1;
    String product2;
    String product3;
    String product4;
    String product5;
    
    void display(){
        System.out.println(product1+" "+product2+" "+product3+" "+product4+" "+product5);
    }
}

public class student {
    public static void main(String[] args) {
        student1 s1= new student1();
        s1.name= "Saran";
        s1.dept = "ECE";
        s1.age = 19;
        s1.display();

        student1 s2 = new student1();
        s2.name =" Saran";
        s2.dept = "ece";
        s2.age = 19;
        s2.display();
        
        student1 s3 = new student1();
        s3.name =" Saran";
        s3.dept = "ece";
        s3.age = 19;
        s3.display();

        employee e = new employee();
        e.id  = 45667;
        e.name = " Saran";
        e.salary = 45000;
        e.display();
        
        car c = new car();
        c.Brand = "ford";
        c.model = "2019";
        c.price = 230000;
        c.display();

        mobile m = new mobile();
        m.Brand = "vivo";
        m.ram = "8 gb";
        m.storage = "256gb";
        m.display();

        book b = new book();
        b.author = "SARAN";
        b.title = "DOOMSDAY";
        b.price = 230000;
        b.display();

        bankacc a = new bankacc();
        a.accno = 123654789;
        a.holder = "Saran";
        a.balance = 0000;
        a.display();

        product q = new product();
        q.product1 = "banana";
        q.product2 = "mango";
        q.product3 = "kiwi";
        q.product4 = " apple";
        q.product5 = "orange";
        q.display();
        
        
        
    }
}
