package btstream;

import java.io.DataOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

public class TestDataOutputStream {
    public static void main(String[] args) {
        String fileName = "data.txt";
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhap tu dieu muon ghi: ");
        String data = sc.nextLine();
        try {
            FileOutputStream fout = new FileOutputStream(fileName);
            DataOutputStream dout = new DataOutputStream(fout);
            
            for(char c : data.toCharArray()){
                dout.writeChar(c);
            }
        }
        catch (IOException e) {
            e.printStackTrace();
        }
    }
}
