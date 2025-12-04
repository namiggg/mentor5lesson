import java.util.Scanner;

public class task2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] arr = new double[7];
        double max = arr[0];
        System.out.println("massivin elementlerini daxil edek");
        for(int i = 0; i < 7;i++){
            arr[i] = sc.nextInt();
            if(max<arr[i]){
                max = arr[i];
            }
        }
        System.out.println("max deyer -> "+max);
    }
}
