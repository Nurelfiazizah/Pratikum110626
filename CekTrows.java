/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Pratikum110626;

import java.util.Scanner;

/**
 *
 * @author HP
 */
public class CekTrows {
     //method exception
    public static void CekAngka(int a)throws Exception{
        //body throw
        if(a<0){
            throw new Exception("nilai tidak boleh negatif");
        }else if(a>100){
            throw new Exception("nilai tidak boleh melebihi 100");
        }
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("masukan sebuah angka=");
        int a = in.nextInt();
        try{
            CekAngka(a);
            System.out.println("nilai berhasil di simpan");
        }catch(Exception ex){
            System.out.println("error"+ex.getMessage());
        }
        
    }
}
    