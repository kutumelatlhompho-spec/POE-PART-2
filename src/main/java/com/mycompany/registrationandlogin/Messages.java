/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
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
public class Messages {
    
    private List<String> sentmessages = new ArrayList<>();
    
    public boolean checkMessageid(String messageid) {
        return messageid != null;
    }
    
    public String checkRecipient (String recipient) {
        if (recipient != null && recipient.length() <= 10 && recipient.startsWith("+27")) {
            return "Valid recipient number";
        } else {
            return "Invalid recipient number";
        }
    } 
    
    public String createMessageHash (String messageid, String content) {
        if (messageid == null || content == null) return "Invalid hash";
        int hashCode = content.hashCode();
        return messageid + ":" + hashCode;
    }
    
    public String sendMessage (String message, int choice) {
        switch (choice) {
            case 1:
                sentmessages.add(message);
                return "Message sent successfully.";
            case 2:
                return "Message disregarded";
            case 3:
                return "Message stored for later";
            default:
                return "Invalid choice.";
        }
    }
    
    public int returnMessages() {
        return sentmessages.size();
    }
    
    public String printMessage (String messageid, String recipient, String content) {
        return "{\n" +
               " \"MessageID\": \"" + messageid + "\",\n" + 
               " \"Recipient\": \"" + recipient + "\",\n" + 
               " \"Content\": \"" + content + "\"\n" + "}";  
    }
    
    public static void main(String[] args) {
        Messages Messages = new Messages();
    }
    
    public void ShowMenu() {
        Scanner input = new Scanner(System.in);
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
         String regex = "^\\+27\\d{9}$";
         input.next();
         
        do {
        System.out.println("Enter Recipient: ");
         recipient = input.nextLine();
         if (!recipient.matches(regex)) {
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
    
    public static void saveMessageToFile(String messageid, String messageHash, String recipient, String content) {
    try {
        FileWriter fw = new FileWriter("messages.txt", true); // true = append mode
        PrintWriter pw = new PrintWriter(fw);

        pw.println("Message ID: " + messageid);
        pw.println("Message Hash: " + messageHash);
        pw.println("Recipient: " + recipient);
        pw.println("Content: " + content);
        pw.println("-----------------------");

        pw.close();
        System.out.println("Message saved to file successfully!");
    } catch (IOException e) {
        System.out.println("Error saving message: " + e.getMessage());
    }
}
  }

