/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package l7q4;

/**
 *
 * @author LENOVO
 */
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
public class L7Q4 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
String inputName = args.length > 0 ? args[0] : "course.txt";   // any text file
        int characters = 0;
        int words = 0;
        int lines = 0;
        try {
            BufferedReader inputStream = new BufferedReader(new FileReader(inputName));
            String line;
            while ((line = inputStream.readLine()) != null) {
                lines++;
                characters += line.length();            // line breaks are not counted
                if (!line.isEmpty()) {
                    words += line.split(" ").length;    // one space between words
                }
            }
            inputStream.close();
        } catch (FileNotFoundException e) {
            System.out.println(inputName + " was not found");
            return;
        } catch (IOException e) {
            System.out.println("Error reading from file");
            return;
        }
        System.out.println("File: " + inputName);
        System.out.println("Characters: " + characters);
        System.out.println("Words: " + words);
        System.out.println("Lines: " + lines);
    }
    
}
