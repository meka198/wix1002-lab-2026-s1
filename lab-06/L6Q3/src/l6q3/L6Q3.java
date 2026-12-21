/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package l6q3;

/**
 *
 * @author LENOVO
 */
import java.util.Arrays;
import java.util.Random;
public class L6Q3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
int[] arr = new int[10];
        Random rand = new  Random();
        
        for (int i = 0; i < arr.length; i++) {
            arr[i] = rand.nextInt(10001);
        }
        System.out.println("Original : "+Arrays.toString(arr));
        reversed(arr);
        System.out.println("Reversed : "+Arrays.toString(arr));
        
    }
    
    public static void reversed(int[] num){
        for (int i = 0; i < num.length; i++) {
            int sum = 0;
            while(num[i]>0){
                int temp = num[i]%10;
                num[i] = num[i]/10;
                sum = sum*10 +temp;
            }
            num[i]= sum;
        }
    }
    
}
