import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
       File file1 = new File("demo.txt");

        try {
            FileWriter writer = new FileWriter("output.sql");


            Scanner reader = new Scanner(file1);

            while(reader.hasNextLine()){
                String data= reader.nextLine();
                String[] studentData= data.split(",");
                System.out.println(studentData[3]);

                writer.write("INSERT INTO STUDENTS_TABLE (ID, FIRST_NAME, LAST_NAME, GRADE, DOB) VALUES ("+ studentData[0] + "," + studentData[1] +
                        "," + studentData[2] + "," + studentData[3] + ","+ studentData[4] + ");\n");


            }
            writer.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
}
