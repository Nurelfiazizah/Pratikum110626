/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pratikum110626;

/**
 *
 * @author HP
 */
import java.util.InputMismatchException;
import java.util.Scanner;
public class CekAngka {
    
     public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int a,b;
        int hasil;
        try{
        System.out.println("Masukkan bilangan pertama : ");
        a = input.nextInt();
        System.out.println("Masukkan bilangan kedua: ");
        b = input.nextInt();
        hasil = a / b;
        System.out.println(a + " / " + b + " = " + hasil);
        }catch(InputMismatchException e){
             System.out.println("Masukkan nilai berupa angka!");
        }catch(ArithmeticException e){
            System.out.println("Nilai ke 2/penyebut tidak boleh 0!");
        }catch(Exception e){
            System.out.println("Error tdk terduga "+e.getMessage());
        }finally{
         System.out.println("Pengecekan Nilai Selesai");
        }
       
        
    
}
}
