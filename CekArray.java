/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Pratikum110626;

/**
 *
 * @author HP
 */
import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.Scanner;
public class CekArray {
    


    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] angka = {10, 20, 30, 40, 50};
        try{
            System.out.println("mau di tampilkan array index ke berapa =");
            int index = input.nextInt();
            System.out.println("nilai array adalah=" + angka[index]);
            System.out.println("mau di bagi berapa");
            int n = input.nextInt();
            int hasil = angka[index] / n;
            System.out.println("hasil pembagian =" + hasil);
        }catch(InputMismatchException ex){
            System.out.println("ketikan input berupa bilangan bulat");
        }catch (ArithmeticException ex){
            System.out.println("angka pembagian tidak boleh 0");
        }catch (ArrayIndexOutOfBoundsException e){
            System.out.println("index di luar range array");
        }finally{
            System.out.println("--------tampilakn array-------");
            System.out.println("cara 1=");
            for(int i=0; i<angka.length; i++)
                System.out.println("" + angka[i]);
            System.out.println();
            System.out.println ("cara 2=");
            System.out.println("sisi  array ="+Arrays.toString(angka));
    }
            
    } 
}