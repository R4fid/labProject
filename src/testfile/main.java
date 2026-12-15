package testfile;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        File file1 = new File("test.txt");
        
        try {
            file1.createNewFile();
            
        }
        catch(Exception e){
            System.out.println("error"+e);
        }
        
        try{
             FileWriter fw = new FileWriter(file1);
             fw.write("hello ");
             fw.close();
        }
        catch(Exception e){
            
        }
        
        try{
            FileReader fr = new FileReader(file1);
            Scanner sc = new Scanner(file1);
            while(sc.hasNextLine()){
                System.out.println(sc.hasNextLine());
            }
        }
        catch(Exception e){
            
        }
       
    }
        
}
