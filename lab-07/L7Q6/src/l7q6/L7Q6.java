/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package l7q6;

/**
 *
 * @author LENOVO
 */
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
public class L7Q6 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
String[] ids = new String[100];
        String[] names = new String[100];
        double[] prices = new double[100];
        int count = 0;

        // 1. product.txt: ProductID,ProductName,ProductPrice on each line.
        try {
            BufferedReader inputStream = new BufferedReader(new FileReader("product.txt"));
            String line;
            while ((line = inputStream.readLine()) != null && count < ids.length) {
                String[] parts = line.split(",");
                ids[count] = parts[0];
                names[count] = parts[1];
                prices[count] = Double.parseDouble(parts[2]);
                count++;
            }
            inputStream.close();
        } catch (FileNotFoundException e) {
            System.out.println("product.txt was not found");
            return;
        } catch (IOException e) {
            System.out.println("Error reading product.txt");
            return;
        }

        // 2. order.txt: OrderID,ProductID,OrderQuantity. Look up each product.
        try {
            BufferedReader inputStream = new BufferedReader(new FileReader("order.txt"));
            System.out.printf("%-10s %-22s %8s %13s %10s%n", "ProductID", "ProductName", "Quantity", "PricePerUnit", "Total");
            String line;
            while ((line = inputStream.readLine()) != null) {
                String[] parts = line.split(",");
                String productId = parts[1];
                int quantity = Integer.parseInt(parts[2]);
                int index = -1;
                for (int i = 0; i < count && index == -1; i++) {
                    if (ids[i].equals(productId)) {
                        index = i;
                    }
                }
                if (index == -1) {
                    System.out.println(parts[0] + ": product " + productId + " is not in product.txt");
                } else {
                    System.out.printf("%-10s %-22s %8d %13.2f %10.2f%n", productId, names[index],
                            quantity, prices[index], quantity * prices[index]);
                }
            }
            inputStream.close();
        } catch (FileNotFoundException e) {
            System.out.println("order.txt was not found");
        } catch (IOException e) {
            System.out.println("Error reading order.txt");
        }
    }
    
}
