package btstream;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class TestFileCopy {
    public static void main(String[] args) {
        String sourceFile = "data.out";
        String destFile = "data.in";
        
        try {
            FileReader reader = new FileReader(sourceFile);
            BufferedReader in = new BufferedReader(reader);
            
            FileWriter writer = new FileWriter(destFile);
            PrintWriter out = new PrintWriter(writer);
            
            String data = in.readLine();
            while(data != null){
                out.println(data);
                data = in.readLine();
            }
            in.close();
            out.close();
        }
        catch (IOException e){
            e.printStackTrace();
        }
    }
}
