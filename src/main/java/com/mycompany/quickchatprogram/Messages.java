/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.quickchatprogram;

import java.io.FileWriter;
import java.util.ArrayList;
import java.util.Scanner;
import java.io.IOException;
/**
 *
 * @author Sinethemba Mbambo 
 */
public class Messages {
    
    private String uniqueMessageID;
    private int numMessageSent;
    private String recipientCell;
    private String messages;
    private String messageHash;
    private String sendMessage;
    
    public void setUniqueMessageID(String uniqueMessageID){
        this.uniqueMessageID = uniqueMessageID;
    }
    public void setNumMessageSent(int numMessageSent){
        this.numMessageSent = numMessageSent;
    }
    public void setRecipientCell(String recipientCell){
        this.recipientCell = recipientCell;
    }
    public void setMessages(String messages){
        this.messages = messages;
    }
    public void setMessageHash(String messageHash){
        this.messageHash = messageHash;
    }
    public void setSendMessage(String sendMessage){
        this.sendMessage = sendMessage;
    }
    public String getUniqueMessageID(){
        return this.uniqueMessageID;
    }
    public int numMessageSent(){
        return this.numMessageSent;
    }
    public  String getReciepientCell(){
        return this.recipientCell;
    }
    public String getMessages(){
        return this.messages;
    }
    public String MessageHash(){
        return this.messageHash;
    }
    public String sendMessage(){
        return this.sendMessage;
    }
    
    public static ArrayList<Messages>sendMessages = new ArrayList <>();
    
    public Messages(String uniqueMessageID, int numMessageSent, String recipientCell, String messages){
        this.uniqueMessageID = uniqueMessageID;
        this.numMessageSent = numMessageSent;
        this.recipientCell = recipientCell;
        this.messages = messages;
        
    }
    
    public boolean checkUniqueMessageID(String uniqueMessageID){
        return this.uniqueMessageID.length()<= 10;
    }
    public String checkRecipientCell(String recipientCell){
        if(recipientCell.length()<=10 && recipientCell.startsWith("+27")){
            return "Invalid recipient cell";
        }
        return " Valid recipient cell";   
    }
    public String createMessageHash(){
        String[] words = messages.split("  ");
        String firstWords = words[0].toUpperCase();
        String lastWords = words[words.length - 1].toUpperCase();
        return uniqueMessageID.substring(0, 2) + ":" + numMessageSent + ":" + firstWords + lastWords;
    }
    public void storeMessage(){
        System.out.println("Message stored");
    }
    
    public String sendMessage(String messages) {

    Scanner input = new Scanner(System.in);

    System.out.println("\nChoose an option:");
    System.out.println("1. Send Message");
    System.out.println("2. Disregard Message");
    System.out.println("3. Store Message to send later");

    int option = input.nextInt();

        switch (option) {
            case 1:
                sendMessages.add(this);   // add message to ArrayList
                return "Message successfully sent";
            case 2:
                return "Message disregarded";
            case 3:
                storeMessage();
                return "Message successfully stored";
            default:
                return "Invalid option selected";
        }
        
}
    public static String printMessages() {

    if (sendMessages.isEmpty()) {
        return "No messages sent";
    }
    StringBuilder output = new StringBuilder();
   
    for (int i = 0; i < sendMessages.size(); i++) {

    output.append("Message ID: ")
          .append(sendMessages.get(i).uniqueMessageID)
          .append("\n");

    output.append("Message Hash: ")
          .append(sendMessages.get(i).messageHash)
          .append("\n");

    output.append("Recipient: ")
          .append(sendMessages.get(i).recipientCell)
          .append("\n");

    output.append("Message: ")
          .append(sendMessages.get(i).messages)
          .append("\n\n");
}
    return output.toString();
    }

    public static int totalMessages(){
        return sendMessages.size();
    } 
    
    public void SaveAllMessages(){
        String jsonEntry = " message ID:"  + uniqueMessageID + "Recipient Cell:" + recipientCell + "Message Hah:" + messageHash;
        
          FileWriter file = null;
        
        try {
            file = new FileWriter ("storeMessages.json", true);
            file.write(jsonEntry);
            
            file.write(System.lineSeparator());
            file.close();
        } catch (IOException e) {
            System.out.println("Error saving message:" + e.getMessage());
        }
    }
 
    
   

    

    
}
