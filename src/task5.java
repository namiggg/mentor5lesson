import java.util.Scanner;

public class task5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[8];
        int say = 0;
        System.out.println("massivin elementlerini daxil edek");
        for(int i = 0; i < 8;i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("massivdeki musbet ededler ->");
        for(int eded : arr){
            if(eded>0){
                say++;
                System.out.print(eded+" ");
            }

        }
        System.out.println("\nmassivde "+say+" musbet eded var");
    }
}
