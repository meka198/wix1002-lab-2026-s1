/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package l7q5;

/**
 *
 * @author LENOVO
 */
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.ObjectInputStream;
public class L7Q5 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
String[] names;
        int[] ages;
        char[] genders;

        // person.dat: an int (the number of records), then name (UTF), age (int), gender (char) per record.
        try {
            ObjectInputStream inputStream = new ObjectInputStream(new FileInputStream("person.dat"));
            int total = inputStream.readInt();
            names = new String[total];
            ages = new int[total];
            genders = new char[total];
            for (int i = 0; i < total; i++) {
                names[i] = inputStream.readUTF();
                ages[i] = inputStream.readInt();
                genders[i] = inputStream.readChar();
            }
            inputStream.close();
        } catch (FileNotFoundException e) {
            System.out.println("person.dat was not found");
            return;
        } catch (IOException e) {
            System.out.println("Problem with file input");
            return;
        }

        // Bubble sort by name; move the age and gender with each name.
        for (int pass = 0; pass < names.length - 1; pass++) {
            for (int i = 0; i < names.length - 1 - pass; i++) {
                if (names[i].compareTo(names[i + 1]) > 0) {
                    String n = names[i]; names[i] = names[i + 1]; names[i + 1] = n;
                    int a = ages[i]; ages[i] = ages[i + 1]; ages[i + 1] = a;
                    char g = genders[i]; genders[i] = genders[i + 1]; genders[i + 1] = g;
                }
            }
        }

        System.out.printf("%-15s %4s  %s%n", "Name", "Age", "Gender");
        for (int i = 0; i < names.length; i++) {
            String gender = genders[i] == 'M' ? "Male" : genders[i] == 'F' ? "Female" : "Unknown";
            System.out.printf("%-15s %4d  %s%n", names[i], ages[i], gender);
        }    }
    
}
