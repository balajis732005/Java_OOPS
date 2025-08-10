package READ_WRITE_OPERATION;

import java.io.File;
import java.util.Scanner;

/*
For Read Write Operation you must give the code in try catch block,
Because, If there is FIleNotFound Exception mean then it will catch by catch block.
 */
public class Read_the_File {
    public static void main(String[] args) {
        try{
            File f = new File("./src/Example.txt"); // We can give Absolute or Relative Path
            Scanner reader = new Scanner(f);
            while(reader.hasNextLine()){ // If there is next link then only while loop run
                System.out.println(reader.nextLine());
            }
            reader.close();
        }
        catch(Exception E){
            System.out.println(E);
        }
    }
}
