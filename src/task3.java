import java.util.Scanner;

public class task3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[10];
        int say = 0;
        System.out.println("massivin elementlerini daxil edek");
        for(int i = 0; i < 10;i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("axtarilan deyeri daxil edin -> ");
        int axtarilan = sc.nextInt();
        for(int eded : arr){
            if(eded==axtarilan){
                say++;
            }
        }
        System.out.println("massivde axtarilan deyerin tekrar sayi -> "+say);
    }
}
