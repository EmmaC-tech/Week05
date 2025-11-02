

/* a. In this class instantiate an instance of each of your logger classes that implement
the Logger interface.

   b. Test both methods on both instances, passing in Strings of your choice.*/




package com.Logger;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Logger asteriskLogger = new AsteriskLogger();
        Logger spacedLogger = new SpacedLogger();

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter a message to log:");
        String userMessage = scanner.nextLine();

        System.out.println("\n=== Asterisk Logger Output ===");
        asteriskLogger.log(userMessage);
        asteriskLogger.error(userMessage);

        System.out.println("\n=== Spaced Logger Output ===");
        spacedLogger.log(userMessage);
        spacedLogger.error(userMessage);
        
        scanner.close();
    }
}


