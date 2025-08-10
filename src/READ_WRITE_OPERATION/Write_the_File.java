package READ_WRITE_OPERATION;

import java.io.File;
import java.io.FileWriter;

public class Write_the_File {
    public static void main(String[] args) {
        try{
            File f = new File("./src/Output.txt"); // We can give Absolute or Relative Path
            FileWriter writer = new FileWriter(f);
            writer.write("hello all I am write in txt file using java\n");
            writer.write("5555");
            System.out.println("FILE WRITTEN SUCCESSFULLY");
            writer.close();
        }
        catch(Exception E){
            System.out.println(E);
        }
    }
}
