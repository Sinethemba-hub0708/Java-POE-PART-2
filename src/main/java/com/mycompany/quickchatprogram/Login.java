/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.quickchatprogram;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 *
 * @author Sinethemba Mbambo
 */
public class Login {
    
        private String firstName;
    private String lastName;
    private String username;
    private String password;
    private String cellphoneNumber;
    
    // Using Getters and Setters
    
    public void setFirstName(String firstName){
        this.firstName = firstName;
    }
    
    public void setLastName(String lastName){
        this.lastName = lastName;
    }
    
    public void setUsername(String username){
        this.username = username;
    }
    
    public void setPassword(String password){
        this.password = password;
    }
    
    public void setCellphoneNumber(String cellphoneNumber){
        this.cellphoneNumber = cellphoneNumber;
    }
    
    public String getFirstName(){
        return this.firstName;
    }
    
    public String getLastName(){
        return this.lastName;
    }
    
    public String getUsername(){
        return this.username;
    }
    
    public String getPassword(){
        return this.password;
    }
    
    public String getCellphoneNumber(){
        return this.cellphoneNumber;
    }
   
    // Creating a method to check if the username is correctly formatted
    public boolean checkUsername(String username){
        return username.length() == 5 && username.contains("_");
    }
    // Creating a method to check if the password is correctly formatted
    public boolean checkPasswordComplexity(String password){
        if (password.length() < 8){
            return false;
        }
        boolean hasUpper = false;
        boolean hasDigit = false;
        boolean hasSpecial = false;
        
        for (int i = 0; i < password.length(); i++){
            char c = password.charAt(i);
            if (Character.isUpperCase(c)) hasUpper = true;
            if (Character.isDigit(c)) hasDigit = true;
            if (!Character.isLetterOrDigit(c)) hasSpecial = true;
        }
        return hasUpper && hasDigit && hasSpecial;
    }
    // Creating a method to check if cellphone number is correctly formatted
    public boolean checkCellphoneNumber(String cellphoneNumber){
        String regex = "^\\+\\d{1,3}\\d{1,10}$";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(cellphoneNumber);
        return matcher.matches();
        }
    // Creating a method to check if the user registered correctly
    public String RegisterUser(String username, String password){
        if (!checkUsername(username)){
            return "The username is incorrectly formatted";
        } if (!checkPasswordComplexity(password)){
            return "The password does not meet the complexity requirements";
        } else{
            this.username = username;
            this.password = password;
            return "The two above conditions have been met, and the user has registered successfully";
        }
    }
    // Creating a method to check if the user loged in correctly
    public boolean LoginUser(String username, String password){
        if (username.equals(username)){
            return true;
        }else if (password.equals(password)){
            return true;
        }
        return true;
    }
    // Creating a method to check the login status
    public String LoginStatus( boolean Authenticated, String firstName, String lastName){
        if(Authenticated){
            return "Welcome" + firstName + " , " + lastName + " its great to see you again";
        } else{
            return "username or password incorrect, please try again";
        }
        
    }
    
    
}
