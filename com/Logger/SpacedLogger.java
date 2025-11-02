package com.Logger;

//Instructions
/*add spaces
between each character of the String argument passed into its methods*/


//CODED
//Private string: only accessible from within the class in which it is declared
 //method to convert each character code to a Character object
//concatenate a sequence of String objects into a single String.



public class SpacedLogger implements Logger {

    private String addSpaces(String message) {   
        return message.chars()
                      .mapToObj(c -> (char) c + " ") 
                      .reduce("", String::concat)
                      .trim();     //removes leading and trailing whitespace from a string
    }

    /*If the log method received “Hello” as an argument, it should print H e l l o*/
    /*The error method should do the same, but with “ERROR:” preceding the spaced
out input (i.e. ERROR: H e l l o)*/
    
    public void log(String message) {
        System.out.println(addSpaces(message));
    }

    
    public void error(String message) {
        System.out.println("ERROR: " + addSpaces(message));
    }
}

