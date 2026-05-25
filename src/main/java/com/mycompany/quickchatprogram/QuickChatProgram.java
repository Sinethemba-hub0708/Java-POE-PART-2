/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.quickchatprogram;
import java.util.Scanner;
/**
 *
 * @author Sinethemba Mbambo
 */
public class QuickChatProgram {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        String username;
        String password;
        int totalMessages;
        String recipientCell;
        String message;
        int option;
        int number = 0;
        
        Login info = new Login();
        
        // Registering user by asking for name and last name
      boolean choice = true;
      while (choice) {
      System.out.print("Enter your first name:");
      String firstName = input.nextLine();
      info.setFirstName(firstName);
     
      System.out.print("Enter your last name:");
      String lastName = input.nextLine();
      info.setLastName(lastName);
     
        System.out.print("Enter your username:");
        username = input.nextLine();
        info.setUsername(username);
        
        if(info.checkUsername(username)){
          System.out.println("Username correctly formatted");
      } else{
          System.out.println("Username incorrectly formatted, username should contain underscore");
      }
      
      System.out.print("Enter your password:");
      password = input.nextLine();
      info.setPassword(password);
      
      if (info.checkPasswordComplexity(password)){
          System.out.println("Password correctly formatted");
      } else{
          System.out.println("Password incorrectly formatted, must contain a number, capital letter, 8 characters and special character");
      
      
      System.out.print("Enter your cellphone Number:");
      String cellphoneNumber = input.nextLine();
      info.setCellphoneNumber(cellphoneNumber);
      
      if (info.checkCellphoneNumber(cellphoneNumber)){
          System.out.println("Cellphone Number correctly formatted");
      } else{
          System.out.println("Cellphone number is not correcty formatted, must have international code");
      }
    }
      String regResult = info.RegisterUser(username, password);
      System.out.println(regResult);
      
      String isLoginStatus = info.LoginStatus(true, firstName, lastName);
      System.out.println(isLoginStatus);
                                                                                                      
            
            System.out.println("\n WELCOME TO QUICKCHAT.");
            System.out.println("How many messages do you want to enter:");
            totalMessages = input.nextInt();
            input.nextLine();
            
            boolean operating = true;
            while (operating){
                
                System.out.println("1. Send Messages");
                System.out.println("2. Show recently sent messages");
                System.out.println("3. Quit");
                
                System.out.println("Choose an option:");
                option = input.nextInt();
                input.nextLine();
                
                switch (option){
                    case 1 :
                        if (number >= totalMessages){
                            System.out.println("You have reached the message limit.");
                            break;
                            
                        }
                        System.out.println("Enter the recipient cell:");
                        recipientCell = input.nextLine();
                        if (recipientCell.equals(recipientCell)){
                            System.out.println("Correct recipient");
                        } else {
                            System.out.println("Invalid recipient");
                        }
                        
                        System.out.println("Enter the message:");
                        message = input.nextLine();
                        
                        if (message.length() > 250){
                            System.out.println("Please enter a message of less than 250 words.");
                        } else{
                            System.out.println("Message sent.");      
                        }
                        
                        
                    case 2 :
                        System.out.println("Coming soon");
                        break;
                        
                    case 3 :
                        System.out.println("Quit");
                        break;
                        
                    default:
                        System.out.println("Invalid option please try again.");                    
                } 
            }
      }
        
    }
}


    

