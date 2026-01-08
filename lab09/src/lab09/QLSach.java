
package lab09;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Scanner;

public class QLSach {
    public static void copyFile(Path srcPath, Path destPath) throws IOException{
        Files.copy(srcPath, destPath, StandardCopyOption.REPLACE_EXISTING);
    }
    
    public static void deleteFile(String srcFile, String backupPath, boolean backup){
        Path src = Paths.get(srcFile);
        Path dest = Paths.get(backupPath);
        
        try {
            if (backup && dest.getParent() != null) {
                Files.createDirectories(dest.getParent());
            }
            if(backup){
                copyFile(src, dest);
            }
            Files.delete(src);
            System.out.println("Da backup va xoa file books.dat");
        }
        catch (IOException e){
            e.printStackTrace();
        }
    }
    
    public static void main(String[] args) {
        String output = "books.dat";
        Scanner sc = new Scanner(System.in);
        Book book = new Book();
        try (PrintWriter out = new PrintWriter(new FileWriter(output, true))) {
            book.nhapThongTin(sc);
            out.println(book.toString());
        } catch (IOException ex) {
            ex.printStackTrace();
        }
        
        System.out.println("---- Gui yeu cau xoa file books.dat ----");
        System.out.print("Nhap duong dan file backup: ");
        String backupPath = sc.nextLine();
        
        deleteFile(output, backupPath, true);
    }
}
