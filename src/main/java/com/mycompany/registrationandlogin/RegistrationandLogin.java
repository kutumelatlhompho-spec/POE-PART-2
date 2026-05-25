/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.registrationandlogin; 
import java.util.Scanner;  
import java.util.ArrayList;
import java.util.List;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.IOException;

/**
 *
 * @author kutum
 */
public class RegistrationandLogin {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        String firstname;
        String lastname;
        String username;
        String password;
        String cellphonenumber;
        
        //Registration
        System.out.println("\n---------Create an account-------------");
        
        System.out.print("Enter your First name: ");
        firstname = input.nextLine();
        
        System.out.print("Enter your Last name: ");
        lastname = input.nextLine();
        
        System.out.print("Enter your username: ");
        username = input.nextLine();
        
        //Check length and underscore
        if (username.length() <=5 && username.contains("_") && username.equals(username) ) {
            System.out.println("Username successfully captured");
       } else {
            System.out.println("Username is not correctly formatted, please insure username contains and underscore and is no more than 5 characters in length.");
        }
        
        System.out.print("Enter your Password: ");
        password = input.nextLine();
       
        
        // Check length, a Capital letter, a number and a special character
         if (password.length() >=8 && password.matches(".*[A-Z].*") && password.matches(".*\\d.*") && password.matches(".*[!@#$%^&*(),.?\":{}|<>].*")) { 
            System.out.println("Password successfully captured");
        } else {
            System.out.println("Password is not correctly formatted, please insure password contains at least eight characters, a capital letter, a number and a special character(@).");
        }
        
        System.out.print("Enter your Cellphone number(include your country code): ");
        cellphonenumber = input.nextLine();
        
        //Check if it starts with International country code(+27) and 12 characters total (+27 + 9 digits)
        String regex = "^\\+27\\d{9}$";
        if (cellphonenumber.matches(regex)) {
            System.out.println("Cellphone number successfully added");
        } else {
            System.out.println("Cellpnone number incorrectly formatted or does not contain international code");
        }
       
         boolean validUsername = username.length() <= 5 && username.contains("_");
         boolean validPassword = password.length() >= 8 &&  password.matches(".*[A-Z].*") && password.matches(".*\\d.*") && password.matches(".*[!@#$%^&*(),.?\":{}|<>].*");
         boolean validCellphonenumber = cellphonenumber.matches(regex);
         
         if (validUsername && validPassword && validCellphonenumber) {
            System.out.println("\nAccount created successfully.");
          
                 //Login 
                  //Calling the login class
         Login login = new Login();
         System.out.println("\n-------Login--------");
         
         System.out.println("Enter your username: ");
         String loginUsername = input.nextLine();
         
         System.out.println("Enter your password: ");
         String loginPassword = input.nextLine();
         
         //Compare login details with registration details
         if (loginUsername.equals(username) && loginPassword.equals(password) ) {
             System.out.println("\nLogin Successful!.\nWelcome " + firstname + " " + lastname + "," + " " + "it is great to see you again!");
             System.out.println("\nWelcome to QuickChat.");
         } else {
             System.out.println("\nLogin failed, please enter correct username and password.");
         }
         
         } else {
             System.out.println("\nAccount not registered, please ensure you create your account with correct username, password and cellphone number.");
         } 
    
Messages Messages = new Messages();

System.out.println("Check messageid: " + Messages.checkMessageid(regex));
         
// the menu system
  int option;
  do {
      System.out.println("\n---------------QuickChat App menu------------");
    System.out.println("1. Send Messages");
    System.out.println("2. Show recently sent messages");
    System.out.println("3. Quit");
    System.out.println("\n Enter your choice: ");
    option = input.nextInt(); 
    input.nextLine();
    
    if (option == 1) {
          System.out.print("How many messages do you want to send? ");
        int numberMessagesCount = input.nextInt();
        
        String recipient;
        input.nextLine();
     do {
        System.out.print("Enter Recipient: ");
         recipient = input.nextLine();
         
        if ( !recipient.matches(regex)) {
             System.out.println("Recipient number invalid, number should not be more than 10 characters and must contain the country code.");
         }
        
     } while (!recipient.matches(regex));
        
        int numtotalmessages = 0;
        
        for (int i = 1; i <= numberMessagesCount; i++) {
            System.out.print("Enter message " + i + ":" );
            String message = input.nextLine();
         if (message.length() > 250) {
             System.out.println("Message" + i + "declined (your message is over 250 characters");
         } else {
               String messageid = String.format("%02d", i);
               String[] words = message.trim().split("\\s+");
               String firstword = words[0];
               String lastword = words[words.length - 1];
               String messageHash = messageid + ":" + i + ":" + ":" + (firstword + lastword).toUpperCase();
               System.out.println("Message ID: " + messageid +" sent.");
               System.out.println("Message Hash: " + messageHash);
               
               System.out.println("\n Choose one of the following options: ");
               System.out.println("1. Send Message");
               System.out.println("2. Disregard Message");
               System.out.println("3. Store Message to send later");
               System.out.println("Enter choice: ");
               int choice = input.nextInt();
               input.nextLine();
               
               if (choice == 1) {
                   System.out.println("Message successfully sent.");
                   numtotalmessages++;
               } else if (choice == 2) {
                   System.out.println("Press 0 to delete the message.");
                   int delete = input.nextInt();
                   input.nextLine();
                   
                   if (delete == 0) {
                       System.out.println("Message deleted.");
                   } else {
                       System.out.println("Message not deleted");
                   }
               } else if (choice == 3) {
                   System.out.println("Message successfully stored");
                    saveMessageToFile(messageid, messageHash, recipient, message);
    numberMessagesCount++;
    numtotalmessages++;
                   
               } else {
                   System.out.println("Invalid choice. Please try again");
               }
               //Displaying full details of the message
               System.out.println("\n------------Message Details-------------");
               System.out.println("Message ID: " + messageid);
               System.out.println("Message Hash: " + messageHash);
               System.out.println("Recipient: " + recipient);
               System.out.println("Content: " + message);
               System.out.println("Totalnumber of messages: " + numtotalmessages);
               System.out.println("\n----------------------------------------");
         } 
        }
  } else if (option == 2) {
      System.out.println("Coming soon");
  } else if (option == 3) {
      System.out.println("Exiting QuickChat. goodbye.");
  } else {
      System.out.print("Invalid option. Please try again.");
  }
    } while (option != 3);
  }
    
   public static void saveMessageToFile(String messageid, String messageHash, String recipient, String message) {
    try {
        FileWriter fw = new FileWriter("messages.txt", true); // true = append mode
        PrintWriter pw = new PrintWriter(fw);

        pw.println("Message ID: " + messageid);
        pw.println("Message Hash: " + messageHash);
        pw.println("Recipient: " + recipient);
        pw.println("Message: " + message);
        pw.println("-----------------------");

        pw.close();
        System.out.println("Message saved to file successfully!");
    } catch (IOException e) {
        System.out.println("Error saving message: " + e.getMessage());
    }
} 
}


    
    
    