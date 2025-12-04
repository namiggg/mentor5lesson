import java.util.Scanner;

public class task1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("massivin olcusunu daxil edin");
        int olchu = sc.nextInt();
        int[] arr = new int[olchu];
        int cem = 0;
        System.out.println("indi ise massivin elementlerini daxil edek");
        for(int i = 0; i < olchu;i++){
            arr[i] = sc.nextInt();
            cem+=arr[i];
        }
        System.out.println("massivin elementlerinin cemi -> "+cem);
        System.out.println("average -> "+cem/olchu);
    }
}
