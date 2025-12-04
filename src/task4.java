import java.util.Scanner;

public class task4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[6];
        System.out.println("massivin elementlerini daxil edek");
        for(int i = 0; i < 6;i++) {
            arr[i] = sc.nextInt()+5;
        }
        for(int eded : arr){
            System.out.print(eded+" ");
        }
    }
}
