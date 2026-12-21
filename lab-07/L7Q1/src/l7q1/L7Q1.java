/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package l7q1;

/**
 *
 * @author LENOVO
 */
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Scanner;
public class L7Q1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
   String[] codes = {"WXES1116", "WXES1115", "WXES1110", "WXES1112"};
        String[] names = {"Programming I", "Data Structure", "Operating System", "Computing Mathematics I"};

        // 1. Store the table: a course code, then its name, for every row.
        try {
            ObjectOutputStream outputStream = new ObjectOutputStream(new FileOutputStream("coursename.dat"));
            for (int i = 0; i < codes.length; i++) {
                outputStream.writeUTF(codes[i]);
                outputStream.writeUTF(names[i]);
            }
            outputStream.close();
        } catch (IOException e) {
            System.out.println("Problem with file output");
            return;
        }

        // 2. Ask for a code, then search coursename.dat for it.
        Scanner keyboard = new Scanner(System.in);
        System.out.print("Enter a course code: ");
        String wanted = keyboard.nextLine().trim();

        String found = null;
        try {
            ObjectInputStream inputStream = new ObjectInputStream(new FileInputStream("coursename.dat"));
            try {
                while (found == null) {
                    String code = inputStream.readUTF();
                    String name = inputStream.readUTF();
                    if (code.equalsIgnoreCase(wanted)) {
                        found = name;
                    }
                }
            } catch (EOFException e) {
                // the end of the file: the code is not in it
            }
            inputStream.close();
        } catch (FileNotFoundException e) {
            System.out.println("coursename.dat was not found");
            return;
        } catch (IOException e) {
            System.out.println("Problem with file input");
            return;
        }

        if (found != null) {
            System.out.println("Course name: " + found);
        } else {
            System.out.println("No course with code " + wanted + " in coursename.dat");
        }
    }
    
}
