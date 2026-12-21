/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package l6q5;

/**
 *
 * @author LENOVO
 */
import java.util.Random;
import java.util.Scanner;
public class L6Q5 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
Random rand = new Random();
        Scanner sc = new Scanner(System.in);
        
        int a ;
        int count =0;
        
        while(true){
            int num1  =rand.nextInt(13);
            int num2  =rand.nextInt(13);
            System.out.println("Enter negetive number to quit : ");
            System.out.print(num1+" x "+num2+" = ");
            
            a =sc.nextInt();
            if(a<0){
                break;
            }
            if(check(num1,num2,a)){
                count++;
            }
        }
        System.out.println("Your score is : "+count);
    }
    public static boolean check (int a , int b , int c){
        return a*b ==c ;
    }
    
}
