
import java.util.Scanner;

public class Bai_13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap so dong n: ");
        int n = sc.nextInt();
        System.out.print("Nhap so cot m: ");
        int m = sc.nextInt();

        int[][] a = new int[n][m];

        // a) Nhập ma trận
        System.out.println("Nhap cac phan tu cua ma tran:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                System.out.print("a[" + i + "][" + j + "] = ");
                a[i][j] = sc.nextInt();
            }
        }
        
        // b) Xuất ma trận
        System.out.println("\nMa tran vua nhap:");
        printMatrix(a);
        
        // c) Tìm phần tử nhỏ nhất
        int minValue = findMinValue(a);
        System.out.println("\nPhan tu nho nhat: " + minValue);
        
        // d) Phần tử lẻ lớn nhất
        Integer result = findMaxOdd(a);
        if(result == null){
            System.out.println("Khong tim thay phan tu le nao");
        }
        else {
            System.out.println("Phan tu le lon nhat la: " + result);
        }
        
        
        // e) Dòng có tổng lớn nhất
        int maxRow = findMaxSumRow(a, n, m);
        System.out.println("Hang co tong lon nhat la: " + maxRow);
        
    }
    
    static void printMatrix(int[][] matrix) {
        for (int[] m : matrix) {
            for (int v : m) {
                System.out.print(v + " ");
            }
            System.out.println("");
        }
    }
    
    static int findMinValue(int [][] matrix){
        int minValue = matrix[0][0];
        for(int[] m : matrix){
            for(int v : m){
                if(v < minValue){
                    minValue = v;
                }
            }
        }
        return minValue;
    }
    
    static Integer findMaxOdd(int [][] matrix){
        Integer result = null;
        for (int[] m : matrix) {
            for (int v : m) {
                if(v % 2 != 0){
                    if(result == null || v > result){
                        result = v;
                    }
                }
            }
        }
        return result;
    }
    
    static int findMaxSumRow(int [][] matrix, int n, int m){
        int maxSum = Integer.MIN_VALUE;
        int result = 0;
        for (int i=0; i<n; i++) {
            int rowSum = 0;
            for (int j=0; j<m; j++) {
                rowSum += matrix[i][j];
            }
            
            if(rowSum > maxSum){
                maxSum = rowSum;
                result = i;
            }
        }
        return result;
    }
}
