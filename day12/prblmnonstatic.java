package day12;

public class prblmnonstatic {
    int sub(int a, int b){
       return a-b; 
    }
    String studdetil(String name, String clg, String Dept){
        return (name+" "+clg+" "+Dept);
    }public static void main(String[] args) {
        prblmnonstatic m = new prblmnonstatic();
        System.err.println("Subract : "+m.sub(10, 5));
        prblmnonstatic s = new prblmnonstatic();
        System.err.println("student : "+s.studdetil("Saran", "DR.NGP", "ECE"));
    }    
}
