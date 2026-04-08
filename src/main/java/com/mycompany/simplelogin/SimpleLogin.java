/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.simplelogin;

/**
 *
 * @author lab_services_student
 */
import java.util.Scanner;
public class SimpleLogin {

    public static void main(String[] args) {
        Scanner scanner = new Scanner (System.in);
        
        String correctUsername = "Admin"; //correct the username 
         System.out.println("Please enter username: ");
         
         String inputUsername = scanner.nextLine(); // read username input 
         System.out.println("Enter email: ");
         String email = scanner.nextLine();
         
         //username validation
         
         if(correctUsername.equalsIgnoreCase(inputUsername.trim())){
             System.out.println("Login successfull");
         
         }else{
             System.out.println("Login failed");
         
         }
        // email validation 
        
       if(email.contains("@")&& email.contains(".")){
           System.out.println("Login successful");
           
       }else{ 
           System.out.println("Invalid email");
       }
       
       
       
         
        
        
       
    }
}
