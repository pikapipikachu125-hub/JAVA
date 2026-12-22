package day11;
import java.util.Scanner;
public class Biodataprinting {
    static  void biodata(String name,String degree,String college,String city,String hobbies,int age){
        System.out.print("My name is "+name);
        System.out.print(".I am currently pursuing bachelors degree in "+degree);
        System.out.print(" at "+college);
        System.out.print(".I am from "+city);
        System.out.print(".My hobbies are "+hobbies);
     System.out.print(".And my age is "+age);
        
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Tell me about yourself: ");
        System.out.print("Enter your name: ");
        String name = in.nextLine();
        System.out.print("Enter your degree: ");
        String degree = in.nextLine();
        System.out.print("Enter your college name: ");
        String college = in.nextLine();
        System.out.print("Enter your city: ");
        String city = in.nextLine();
        System.out.print("Enter your hobbies: ");
        String hobbies = in.nextLine();
        System.out.print("Enter your age: ");
        int age = in.nextInt();
        biodata(name, degree, college, city, hobbies, age);
in.close();
    }

}// method 2


    


    

