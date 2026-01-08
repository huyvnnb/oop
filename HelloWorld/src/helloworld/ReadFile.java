package helloworld;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class ReadFile {
    public static void main(String[] args) throws FileNotFoundException {
        BufferedReader br = new BufferedReader(new FileReader("src/helloworld/sinhvien.txt"));
        
        String s = "";
        try {
            s = br.readLine();
        } catch (IOException e){
        }
        
        System.out.println(s);
    }
}
