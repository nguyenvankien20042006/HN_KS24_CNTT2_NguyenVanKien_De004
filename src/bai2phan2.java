import java.util.Scanner;
public class bai2phan2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int num=0;
        int maxCount=0;
        int [] arr = new int[n];
        // nhap mang
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        // kiem tra xem cap do co tong bang k khong
        for(int i=0; i<n; i++){
            int count=0;
            for(int j=0; j<n; j++){
                if(arr[i]==arr[j]){
                    count++;
                }
            }
            if(maxCount<count){
                maxCount=count;
                num=arr[i];
            }
        }
        System.out.println("So xuat hien nhieu nhat"+num);
        System.out.println("So lan" +maxCount);
    }
}
