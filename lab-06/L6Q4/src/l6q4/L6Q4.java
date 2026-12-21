/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package l6q4;

/**
 *
 * @author LENOVO
 */
public class L6Q4 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
 int a = 200;
        int b =625;
        System.out.println("GCD : "+GCD(a,b));
    }
    
    public static int GCD(int num1 , int num2){
        while(num2!=0){
            
            int remainder = num1 % num2;
            num1 = num2;
            num2 = remainder;
        }
        return num1;
    }
    
}
