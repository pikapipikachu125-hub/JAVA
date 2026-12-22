package day12;
public class arraypassing {
static void display(int[] arr) {
    for (int i =0;i<arr.length;i++){
        System.out.println(arr[i]);
    }
}
    static int sum(int[] a){
        int sum =0;
        for (int i=0;i<a.length;i++){
            sum=sum+a[i];
        }
        
        return sum;
    }
static double average(int[] arr) {
    int sum=0;
    for (int i=0;i<arr.length;i++){
        sum=sum+arr[i];
    }
    double average = sum/arr.length;
    return average;
}
static int largest(int []a) {
    int max = a[0];
    for (int i=0;i<a.length;i++)
       { if(max<a[i]){
            max= a[i];
        }}
        return max;
    
}
static int smallest(int []a) {
    int min = a[0];
    for (int i=0;i<a.length;i++)
       { if(min>a[i]){
            min= a[i];
        }}
        return min;
    
}
static int even(int[]a) {
    int even =0;
    for (int i=0;i<a.length;i++){
        if(a[i]%2==0){
            even++;
        }
        
    }return even;
}
static int odd(int[]a) {
    int odd =0;
    for (int i=0;i<a.length;i++){
        if(a[i]%2!=0){
            odd++;
        }
    }
    return odd;
}
static int positive(int[]a) {
    int positive=0;
    for (int i=0;i<a.length;i++){
        if(a[i]>0){
            positive++;
        }
    }
    return positive;
}
static int negative(int[]a) {
    int negative=0;
    for (int i=0;i<a.length;i++){
        if(a[i]<0){
            negative++;
        }
    }
    return negative;
}
static int search(int a[]) {
    int target =60;
    int low = 0;
    int high = a.length-1;
    while(low<high){
        int mid= (low+high)/2;
        if (a[mid]==target){
            return mid;
        }else if(a[mid]<target){
         low = mid+1;
         return low;
        }
        else{
            high =mid-1;
        }return high;
    } return 0;
}


    public static void main(String[]args){
        int[] arr = {10,-20,30,-40,50};
        display(arr);
        int[] a ={20,50,60,40,90,80};
        System.out.println("Total Sum = "+sum(a));
        System.out.println("Average = "+average(a));
        System.out.println("Max: " + largest(a));
        System.out.println("Min: " + smallest(a));
        System.out.println("Even :"+even(a));
        System.out.println("Odd :"+odd(a));
        System.out.println("pos:"+positive(arr));
        System.out.println("neg :"+negative(arr));
        System.out.println("Search :"+search(a));
    }
}

