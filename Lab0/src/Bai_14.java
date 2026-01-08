
import java.util.Scanner;


public class Bai_14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap so dong n: ");
        int n = sc.nextInt();
        System.out.print("Nhap so cot m: ");
        int m = sc.nextInt();

        int[][] a = new int[n][m];

        // a) Nhập ma trận
        System.out.println("Nhap cac phan tu cua ma tran (0 < a[i][j] < 100):");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                do {
                    System.out.print("a[" + i + "][" + j + "] = ");
                    a[i][j] = sc.nextInt();
                    if(a[i][j] <= 0 || a[i][j] >= 100){
                        System.out.println("Phan tu phai nam trong khoang (0, 100)");
                    }
                } while(a[i][j] <= 0 || a[i][j] >= 100);
                
            }
        }
        
        int maxVal = a[0][0];
        int maxRow = 0, maxCol = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (a[i][j] > maxVal) {
                    maxVal = a[i][j];
                    maxRow = i;
                    maxCol = j;
                }
            }
        }
        System.out.println("\n(a) Phan tu lon nhat la " + maxVal +
                           " tai vi tri [" + maxRow + "][" + maxCol + "]");
        
        
        int[][] primeMatrix = new int[n][m];
        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                if(isPrime(a[i][j])){
                    primeMatrix[i][j] = a[i][j];
                }
                else{
                    primeMatrix[i][j] = 0;
                }
            }
        }
        System.out.println("\n(b) Ma tran chi giu lai cac so nguyen to (phan tu khac nguyen to = 0):");
        printMatrix(primeMatrix);
        
        sortColumns(a);
        System.out.println("\n(c) Ma tran sau khi sap xep cac cot tang dan:");
        printMatrix(a);
        
        
    }
    
    static boolean isPrime(int n) {
        if (n < 2) return false;
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

    // Hàm in ma trận
    static void printMatrix(int[][] matrix) {
        for (int[] row : matrix) {
            for (int v : row) {
                System.out.printf("%4d", v);
            }
            System.out.println();
        }
    }

    static void sortColumns(int[][] matrix) {
        int n = matrix.length;
        int m = matrix[0].length;

        for (int j = 0; j < m; j++) {
            for (int i = 0; i < n - 1; i++) {
                for (int k = i + 1; k < n; k++) {
                    if (matrix[i][j] > matrix[k][j]) {
                        int temp = matrix[i][j];
                        matrix[i][j] = matrix[k][j];
                        matrix[k][j] = temp;
                    }
                }
            }
        }
    }
}
