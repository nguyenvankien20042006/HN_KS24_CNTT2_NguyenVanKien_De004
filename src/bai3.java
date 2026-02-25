import java.util.Scanner;

public class bai3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int flag = -1;  // bien co
        int []arr = new int[n];
        // nhap mang
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        int k = sc.nextInt();
        // kiem tra xem 2 phan tu trong mang co tong bang k khong
        for(int i=0; i<n; i++){
            for(int j=i+1; j<n; j++){
                if(arr[i]+arr[j]==k){
                    System.out.println("Cap tim duoc "+arr[i]+"va" +arr[j]);
                    flag = 1;
                    break;
                }
            }
        }
        if(flag == -1){
            System.out.println("Khong ton tai cap");
        }
    }
}
