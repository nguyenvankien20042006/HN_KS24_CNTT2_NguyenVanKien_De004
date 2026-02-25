import java.util.Scanner;
public class bai2phan1 {
    public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            int flag = 1;  // bien co
            int [] arr = new int[n];
            // nhap mang
            for(int i=0; i<n; i++){
                arr[i] = sc.nextInt();
        }
            // kiem tra doi xung
            for(int i=0; i<n/2; i++){
                if(arr[i] != arr[n-i-1]){
                    flag = -1;
                    break;
                }
            }
            // in ra ket qua
            if(flag == -1){
                System.out.println("Mang khong doi xung");
            }else{
                System.out.println("Mang doi xung");
            }
    }
}