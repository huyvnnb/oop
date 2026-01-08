import java.util.Scanner;

public class Bai_12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // Nhập số phần tử
        System.out.print("Nhap so phan tu n: ");
        int n = sc.nextInt();
        int[] a = new int[n];
        
        // Nhập mảng
        for (int i = 0; i < n; i++) {
            System.out.print("a[" + i + "] = ");
            a[i] = sc.nextInt();
        }
        
        // a) Xuất mảng
        System.out.println("\nCac phan tu cua mang:");
        for (int i = 0; i < n; i++) {
            System.out.print(a[i] + " ");
        }
        System.out.println();
        
        // b) Tìm max, min
        int max = a[0];
        int min = a[0];
        for (int i = 1; i < n; i++) {
            if (a[i] > max) max = a[i];
            if (a[i] < min) min = a[i];
        }
        System.out.println("\nGia tri lon nhat: " + max);
        System.out.println("Gia tri nho nhat: " + min);
        
        // c) Đếm số chẵn
        int evenCount = 0;
        for (int i = 0; i < n; i++) {
            if (a[i] % 2 == 0) evenCount++;
        }
        System.out.println("\nSo phan tu chan: " + evenCount);
        
        // d) Tìm các phần tử là số nguyên tố
        System.out.print("\nCac so nguyen to trong mang: ");
        for (int i = 0; i < n; i++) {
            if (isPrime(a[i])) {
                System.out.print(a[i] + " ");
            }
        }
        System.out.println();
        
        // e) Sắp xếp mảng tăng dần
        for(int i=0; i<n-1; i++){
            int curr = i;
            for(int j=i+1; j<n; j++){
                if(a[j] < a[curr]){
                    curr = j;
                }
            }
            if(curr > i){
                int tmp = a[i];
                a[i] = a[curr];
                a[curr] = tmp;
            }
        }
        System.out.println("\nMang sau khi sap xep tang dan:");
        for (int num : a) {
            System.out.print(num + " ");
        }
        System.out.println();
        
        // f) Tìm phần tử có giá trị x
        System.out.print("\nNhap gia tri x can tim: ");
        int x = sc.nextInt();
        boolean found = false;
        for (int i = 0; i < n; i++) {
            if (a[i] == x) {
                System.out.println("Tim thay " + x + " tai vi tri a[" + i + "]");
                found = true;
            }
        }
        if (!found) {
            System.out.println("Khong tim thay " + x + " trong mang.");
        }
    }

    static boolean isPrime(int num) {
        if (num < 2) return false;
        for (int i = 2; i * i <= num; i++) {
            if (num % i == 0) return false;
        }
        return true;
    }
}
