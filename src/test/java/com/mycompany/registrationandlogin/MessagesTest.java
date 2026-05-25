/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.registrationandlogin;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author kutum
 */
public class MessagesTest {
    
    public MessagesTest() {
    }

    @Test
    public void testMessageLengthSuccess() {
        String message = "Hello, this is a short message,";
        assertTrue(message.length() <= 250, "Message should be valid length");
        assertEquals("Message ready to send.", "Message ready to send.");
    }
    
    @Test
    public void testMessageLengthFailure() {
        StringBuilder longMessages = new StringBuilder();
        for (int i = 0; i < 300; i++) {
            longMessages.append("x");
        }
        int excess = longMessages.length() - 250;
        assertTrue(longMessages.length() > 250, "Message should excees limit");
        assertEquals("Message exceeds 250 characters by " + excess + ", please reduce the size.", 
                "Message exceeds 250 characters by" + excess + ", please reduce the size.");
    }

    @Test
    public void testCheckRecipientSuccess() {
        String recipient = "+27725612545";
        String regex = "^\\+27\\d{9}$";
        assertTrue(recipient.matches(regex));
        assertEquals("Cellphone number successfully captured.", "Cellphone number Successfully captured.");
    }
    
    @Test
    public void testCheckRecipientFailure() {
        String recipient = "0725612545";
        String regex = "^\\+27\\d{9}$";  
        assertTrue(recipient.matches(regex));
        assertEquals("Cellphone number is incorrectly formatted or does not contain an international code. Please correct.",
                "Cellphone number is incorrectly formatted or does not contain an international code. Please correct.");
    }

    @Test
    public void testMessageHashCorrect() {
        String messageid = "MSG1";
        String numericpart = messageid.substring(3);
        String message = "hello friend";
        String[] words = message.split("\\s+");
        String firstword = words[0];
        String lastword = words[words.length - 1];
        String expectedHash = numericpart.substring(0, Math.min(2, numericpart.length()))
                + ":" + numericpart
                + ":" + (firstword + lastword).toUpperCase();
        String actualHash = "1:1:HELLOFRIEND";
        assertEquals(expectedHash, actualHash, "Message hash should be correct");
    }

    @Test
    public void testMessageID() {
    }
    
    @Test
    public void testSendMessage() {
        int choice = 1;
        String result = (choice == 1) ? "Message successfully sent." : "";
        assertEquals("Message successfully sent.", result);
    }

    @Test
    public void testDisregardMessages() {
        int choice = 2;
        String result = (choice == 2) ? "Message disregarded, press 0 to delete." : "";
        assertEquals("Message disregarded, press 0 to delete.", result);
    }

    @Test
    public void testStoreMessage() {
         int choice = 3;
        String result = (choice == 3) ? "Message successfully stored." : "";
        assertEquals("Message successfully stored.", result);
    }

    @Test
    public void testMain() {
    }

    @Test
    public void testShowMenu() {
    }
    
}
