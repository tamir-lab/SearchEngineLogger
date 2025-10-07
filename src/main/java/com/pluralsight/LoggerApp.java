package com.pluralsight;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.time.LocalDateTime;
import java.util.Scanner;

public class LoggerApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String term = "";
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter("logs.txt",true));
            writer.write(LocalDateTime.now() + " launch\n");
            while(!term.equalsIgnoreCase("x")){
                System.out.println("Enter a search term (X to exit):");
                term = scanner.nextLine();
                if (!term.equalsIgnoreCase("x")) {
                    writer.write(LocalDateTime.now() + " " + term +"\n");
                }
                writer.write(LocalDateTime.now() + " exit\n");
            }
            writer.close();
        } catch (Exception e) {
            System.out.println("Something went wrong");
        }
        scanner.close();


    }
}
