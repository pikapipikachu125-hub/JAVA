package day13;

class method{
    int a;          /// attributes : class la variable ahh sub class create panni atha main class la iruthu call pannanum
    double b;
    String c;

    void display(){
        System.out.println(a+" "+b+" "+c);
    }
}

public class classobjconstructors {
    public static void main(String[] args) {
        method m1 = new method(); // class la irukurathu ahh call pannurathu obj create panni irukom
        m1.a= 10;
        m1.b=15.2;
        m1.c ="Saran";
        m1.display();
    }
    
}
