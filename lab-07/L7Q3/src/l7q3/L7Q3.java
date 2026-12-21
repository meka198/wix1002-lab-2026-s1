/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package l7q3;

/**
 *
 * @author LENOVO
 */
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;
public class L7Q3 {

   
    static String reverse(String line) {
        String result = "";
        for (int i = line.length() - 1; i >= 0; i--) {
            result += line.charAt(i);
        }
        return result;
    }

    public static void main(String[] args) {
String inputName = args.length > 0 ? args[0] : "course.txt";   // any text file
        try {
            BufferedReader inputStream = new BufferedReader(new FileReader(inputName));
            PrintWriter outputStream = new PrintWriter(new FileOutputStream("reverse.txt"));
            String line;
            int count = 0;
            while ((line = inputStream.readLine()) != null) {
                outputStream.println(reverse(line));
                count++;
            }
            inputStream.close();
            outputStream.close();
            System.out.println(count + " lines of " + inputName + " reversed into reverse.txt");
        } catch (FileNotFoundException e) {
            System.out.println(inputName + " was not found");
        } catch (IOException e) {
            System.out.println("Error reading from file");
        }
    }
    
}
