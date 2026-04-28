import java.util.Scanner;

public class HW1 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int temp;
        System.out.println("Nhập số lượng phần tử của mảng");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("Nhập các phần tử của mảng: ");
        for(int i = 0; i < n; i++) {
            System.out.print("Phần tử thứ " + (i+1) +":");
            arr[i] = sc.nextInt();
        }
        for(int i = 0; i < n - 1; i++) {
            for(int j = i+1; j < n; j++) {
                if(arr[i] <= arr[j]) {
                    temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }
        System.out.println("Mảng sau khi sắp xếp giảm dần: ");
        for(int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
