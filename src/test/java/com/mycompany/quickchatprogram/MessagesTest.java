/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.quickchatprogram;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author Sinethemba Mbambo
 */
public class MessagesTest {
    
    public MessagesTest() {
    }
    
    @BeforeAll
    public static void setUpClass() {
    }
    
    @AfterAll
    public static void tearDownClass() {
    }
    
    @BeforeEach
    public void setUp() {
    }
    
    @AfterEach
    public void tearDown() {
    }

    /**
     * Test of setUniqueMessageID method, of class Messages.
     */
    @Test
    public void testSetUniqueMessageID() {
        System.out.println("setUniqueMessageID");
       // String uniqueMessageID = "";
       // Messages instance = new Messages( );
        //instance.setUniqueMessageID(uniqueMessageID);
        //("The test case is a prototype.");
    }

    /**
     * Test of setNumMessageSent method, of class Messages.
     */
    @Test
    public void testSetNumMessageSent() {
        System.out.println("setNumMessageSent");
       // int numMessageSent = 0;
        //Messages instance = null;
        //instance.setNumMessageSent(numMessageSent);
        //("The test case is a prototype.");
    }

    /**
     * Test of setRecipientCell method, of class Messages.
     */
    @Test
    public void testSetRecipientCell() {
        System.out.println("setRecipientCell");
        //String recipientCell = "";
        //Messages instance = null;
       // instance.setRecipientCell(recipientCell);
        //("The test case is a prototype.");
    }

    /**
     * Test of setMessages method, of class Messages.
     */
    @Test
    public void testSetMessages() {
        System.out.println("setMessages");
       //String messages = "";
       // Messages instance = null;
        //instance.setMessages(messages);
        //("The test case is a prototype.");
    }

    /**
     * Test of setMessageHash method, of class Messages.
     */
    @Test
    public void testSetMessageHash() {
        System.out.println("setMessageHash");
       // String messageHash = "";
       // Messages instance = null;
       // instance.setMessageHash(messageHash);
        //("The test case is a prototype.");
    }

    /**
     * Test of setSendMessage method, of class Messages.
     */
    @Test
    public void testSetSendMessage() {
        System.out.println("setSendMessage");
        //String sendMessage = "";
        //Messages instance = null;
        //instance.setSendMessage(sendMessage);
        //("The test case is a prototype.");
    }

    /**
     * Test of getUniqueMessageID method, of class Messages.
     */
    @Test
    public void testGetUniqueMessageID() {
        System.out.println("getUniqueMessageID");
       // Messages instance = null;
        //String expResult = "";
        //String result = instance.getUniqueMessageID();
        //assertEquals(expResult, result);
        //("The test case is a prototype.");
    }

    /**
     * Test of numMessageSent method, of class Messages.
     */
    @Test
    public void testNumMessageSent() {
        System.out.println("numMessageSent");
       // Messages instance = null;
        //int expResult = 0;
        //int result = instance.numMessageSent();
        //assertEquals(expResult, result);
        //("The test case is a prototype.");
    }

    /**
     * Test of getReciepientCell method, of class Messages.
     */
    @Test
    public void testGetReciepientCell() {
        System.out.println("getReciepientCell");
       // Messages instance = null;
        //String expResult = "";
        //String result = instance.getReciepientCell();
        //assertEquals(expResult, result);
        //("The test case is a prototype.");
    }

    /**
     * Test of getMessages method, of class Messages.
     */
    @Test
    public void testGetMessages() {
        System.out.println("getMessages");
        //Messages instance = null;
        //String expResult = "";
        //String result = instance.getMessages();
        //assertEquals(expResult, result);
        //("The test case is a prototype.");
    }

    /**
     * Test of MessageHash method, of class Messages.
     */
    @Test
    public void testMessageHash() {
        System.out.println("MessageHash");
       // Messages instance = null;
        //String expResult = "";
       // String result = instance.MessageHash();
       // assertEquals(expResult, result);
        //("The test case is a prototype.");
    }

    /**
     * Test of sendMessage method, of class Messages.
     */
    @Test
    public void testSendMessage_0args() {
        System.out.println("sendMessage");
        //Messages instance = null;
        //String expResult = "";
        //String result = instance.sendMessage();
        //assertEquals(expResult, result);
        //("The test case is a prototype.");
    }

    /**
     * Test of checkUniqueMessageID method, of class Messages.
     */
    @Test
    public void testCheckUniqueMessageID() {
        System.out.println("checkUniqueMessageID");
        Messages instance = new Messages("12345",
            1,
            "+27831234567",
            "Hello");
        boolean result = instance.checkUniqueMessageID("12345");
        assertEquals(true, result);  
    }

    /**
     * Test of checkRecipientCell method, of class Messages.
     */
    @Test
    public void testCheckRecipientCell() {
         Messages instance = new Messages(
            "12345",
            1,
            "+27831234567",
            "Hello World"
    );

    String result = instance.checkRecipientCell("+27831234567");

    assertEquals(" Valid recipient cell", result);
}
 
        
    }

    /**
     * Test of createMessageHash method, of class Messages.
     */
    @Test
    public void testCreateMessageHash() {
         Messages instance = new Messages(
            "12ABC",
            1,
            "+27831234567",
            "Hello World"
    );

    String result = instance.createMessageHash();

    assertEquals("12:1:HELLOWORLD", result);
    
    }

    /**
     * Test of storeMessage method, of class Messages.
     */
    @Test
    public void testStoreMessage() {
         Messages instance = new Messages(
            "12345",
            1,
            "+27831234567",
            "Stored Message"
    );

    instance.storeMessage();
    }

    /**
     * Test of sendMessage method, of class Messages.
     */
    @Test
    public void testSendMessage_String() {
        System.out.println("sendMessage");

    Messages instance = new Messages(
            "12345",
            1,
            "+27831234567",
            "Hello World"
    );

    String result = instance.sendMessage("Hello World");

    assertNotNull(result);
    }

    /**
     * Test of printMessages method, of class Messages.
     */
    @Test
    public void testPrintMessages() {
        Messages msg = new Messages(
            "12345",
            1,
            "+27831234567",
            "Test Message"
    );

    Messages.sendMessages.add(msg);

    String result = Messages.printMessages();

    assertTrue(result.contains("Test Message"));
    }

    /**
     * Test of totalMessages method, of class Messages.
     */
    @Test
    public void testTotalMessages() {
        int before = Messages.totalMessages();

    Messages msg = new Messages(
            "99999",
            1,
            "+27831234567",
            "Another Message"
    );

    Messages.sendMessages.add(msg);

    int after = Messages.totalMessages();

    assertEquals(before + 1, after);
    }

    /**
     * Test of SaveAllMessages method, of class Messages.
     */
    @Test
    public void testSaveAllMessages() {
         Messages instance = new Messages(
            "12345",
            1,
            "+27831234567",
            "Save Message"
    );

    instance.SaveAllMessages();
    
}
