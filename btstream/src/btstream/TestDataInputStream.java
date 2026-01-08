package btstream;

import java.io.DataInputStream;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;

public class TestDataInputStream {
    public static void main(String[] args) {
        String filename = "data.txt";
        try {
            FileInputStream fin = new FileInputStream(filename);
            DataInputStream din = new DataInputStream(fin);
            while(true){
                System.out.print(din.readChar());
            }     

        } catch (EOFException e){
            
        }
        catch(IOException e){
            e.printStackTrace();
        }
    }
}
