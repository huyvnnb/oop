
package lab092;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class QLSach {
    public static void ghiFile(String filename, List<Book> list) {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(filename))) {
            out.writeObject(list);
        }
        catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    public static List<Book> docFile(String filename) {
        List<Book> list = null;
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(filename))) {
            list = (ArrayList<Book>) in.readObject();
        }
        catch (ClassNotFoundException e) {
            
        }
        catch (IOException e) {
            e.printStackTrace();
        }
        return list;
    }
    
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
        System.out.println("--- Nhap thong tin sach ---");
        Scanner sc = new Scanner(System.in);
        Book b = new Book();
        List<Book> list = new ArrayList<>();
        while(true) {
            b.nhapThongTin(sc);
            list.add(b);
            
            System.out.print("Tiep tuc (1/0): ");
            int choice = Integer.parseInt(sc.nextLine());
            if(choice == 0) {
                break;
            }
        }
        
        ghiFile("books.dat", list);
        List<Book> ds = docFile("books.dat");
        for(Book book : ds) {
            System.out.println(book);
        }
        
        System.out.println("---- Gui yeu cau xoa file books.dat ----");
        System.out.print("Nhap duong dan file backup: ");
        String backupPath = sc.nextLine();
        
        deleteFile("books.dat", backupPath, true);
        
    }
}
