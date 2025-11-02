package com.Logger;

// implements to inherit from parent "Logger"//

public class AsteriskLogger implements Logger {

    
    public void log(String message) {
        System.out.println("***" + message + "***"); //3 asterisks on either side of the String
    }

 /*the String it receives insidea box of asterisks, with the String preceded by the word “ERROR:”*/
    public void error(String message) {
        String errorMessage = "ERROR: " + message;
        String border = "*".repeat(errorMessage.length() + 6);
        System.out.println(border);
        System.out.println("***" + errorMessage + "***");
        System.out.println(border);
    }
}

