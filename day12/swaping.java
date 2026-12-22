package day12;

public class swaping {
    public static void main(String[] args) {
        int arr[] = {10,20,40,50};
        int i;
        for (i=0;i<arr.length/2;i++){
            int temp= arr[arr.length-1-i];
            arr[arr.length-1-i]=arr[i];
            arr[i]=temp;
        }for (int x:arr)
            System.out.print(x+" ");
    }
}
