package org.example;

import java.io.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        try {

            BufferedWriter writer = new BufferedWriter(
                    //What happen if the file does not exist? Exception or new file created
                    // look under target -> students.txt
                    // target-> classes -> Main::class (binary)

                    // If you want to turn on append mode, at true as the second argyument
                    new FileWriter(
                            "students.txt"
                            ,true
                    )
            );
            writer.write("Ali - Computer Science");
            writer.newLine();
            writer.write("Siti - Information Technology");
            System.out.println("File written successfully");

            writer.close(); // Close the file once written


            // Buffered Reader

            BufferedReader reader = new BufferedReader(new FileReader("students.txt"));
            String line;
            while
                    // While the data is still there
            ((line = reader.readLine())!= null){
                System.out.println(line);

            }
            reader.close();

        } catch (IOException e) {
            // IOException
            System.out.println("File writing failed");
        }

        /// Check File exists

        File file = new File("students.txt");
        if (file.exists()) {
            System.out.println("File exits");
        }
        else {
            System.out.println("File not found");
        }

        // Get tge file information
        System.out.println("File name "+file.getName());

        // Compare with topic lab 22 on Paths -> The new Path API
        System.out.println("File path: "+file.getAbsolutePath());

        System.out.println("File size :" +file.length() + " bytes");

        boolean deleted = file.delete();
        System.out.println("Deleted: "+deleted);
    }
}