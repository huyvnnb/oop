
package btstream;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;


public class TestFileWriter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhap noi dung muon ghi");
        String data = sc.nextLine();
        String fileName = "data.out";
        try {
            FileWriter writer = new FileWriter(fileName);
            PrintWriter out = new PrintWriter(writer);
            
            out.println(data);
            out.close();
            
        } catch (IOException e){
            e.printStackTrace();
        }
    }
}
