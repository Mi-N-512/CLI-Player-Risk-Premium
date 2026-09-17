/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.testprojectprld;

import java.util.Scanner;

/**
 *
 * @author Contributor
 */
public class Testprojectprld {

    public static void main(String[] args) {
          /*  int gamesPlayedCounter = 1;
        String bonusEligible = "false"; // initialize flag
        int salary = 0;
        int WPG = 24000; // wage per game to avoid magic numbers
        String userResponse;
        int numOfGames;

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the number of games played:");
        numOfGames = scanner.nextInt();

        while (gamesPlayedCounter < numOfGames + 1) {
            System.out.println("Did the player participate in a game? (Enter 'Yes' or 'No')");
            userResponse = scanner.next();

            if (userResponse.equalsIgnoreCase("Yes")) {
                // counter used to count number of games played starting at number 1
                gamesPlayedCounter++;
            }
        }

        salary = gamesPlayedCounter * WPG; // calculation for the salary without the bonus as all players need to be paid

        if (gamesPlayedCounter >= 10) {
            bonusEligible = "true";
            // flag set to true if the requirements of playing a minimum of 10 games is true
        }

        System.out.println("Player's salary: R" + salary); // shows player's salary

        if (bonusEligible.equalsIgnoreCase("true")) {
            // if-else statement to display if the player qualifies for a bonus
            System.out.println("You are eligible for a bonus of R5000.");
        } else {
            System.out.println("You are not eligible for a bonus.");
        }

        scanner.close();
    }*/
            Scanner scanner = new Scanner(System.in);
        
        System.out.println("Enter player's age: ");
        int age = scanner.nextInt();
        
        System.out.println("Enter player's salary: ");
        double salary = scanner.nextDouble();
        
        double premiumPercentage;
        
        if (age > 25) {
            System.out.println("Player requires risk assessment.");
            System.out.println("Enter player's risk level (high, medium, low): ");
            String riskLevel = scanner.next();
            
            switch (riskLevel) {
                case "high":
                    premiumPercentage = 7;
                    break;
                case "medium":
                    premiumPercentage = 4;
                    break;
                case "low":
                    premiumPercentage = 2;
                    break;
                default:
                    System.out.println("Invalid risk level. Setting premium percentage to 0.");
                    premiumPercentage = 0;
                    break;
            }
        } else {
            premiumPercentage = 0;
        }
        
        double premiumAmount = (premiumPercentage / 100) * salary;
        System.out.println("The premium will constitute " + premiumPercentage + "% of the salary.");
        System.out.println("The premium amount is: $" + premiumAmount);
    }
    }

