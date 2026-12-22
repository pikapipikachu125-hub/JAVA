package day13;

class  sample {
    int consumernumber;
    String consumername;
    int consumedunits;
    int total =0;

    public sample(String n, int no,int unit) {
    consumedunits = unit;
    consumername = n;
    consumernumber = no;
    }
    void calculate (){
        if (consumedunits<=100){
            total = total + consumedunits*2;
        }else if (consumedunits >100 && consumedunits<200 ){
            total = total+(100*2)+(consumedunits-100)*3;
        }else if(consumedunits>=200 && consumedunits<400){
            total=total+(100*2)+(100*3)+(consumedunits-200)*5;
        }else if (consumedunits>=400){
            total = total+(100*2)+(100*3)+(200*5)+(consumedunits-400)*7;
        }
System.out.println(consumernumber);
System.out.println(consumername);
System.out.println(consumedunits);
System.out.println(total);
        }
    }
    

public class eletricitybill {
    public static void main(String[] args) {
        sample u = new sample("Saran", 101, 300);
        u.calculate();
    
    }
}
