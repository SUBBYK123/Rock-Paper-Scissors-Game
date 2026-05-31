
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author Mohammad Khurram
 */
public class RockPaperScissors {

    static Scanner scan = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.println("Let's play Rock Paper Scissors.\n\nWhen I say 'shoot', Choose: rock, paper, or scissors.\n\nAre you ready? Write 'yes' if you are");
        decision();
        results();
    }

    public static void decision() {
        String word = scan.nextLine();

        if (word.equals("yes")) {
            System.out.println("\nGreat!\n\nrock - paper - scissors, shoot!");
            results();
        } else {
            System.out.println("\nDarn, some﻿ other time...!");
            System.exit(0);
        }
    }

    public static void results() throws IllegalStateException {
        String userChoice = scan.nextLine();
        switch (userChoice) {
            case "rock":
                System.out.println("\nYou chose rock");
                break;
            case "paper":
                System.out.println("\nYou chose paper");
                break;
            case "scissors":
                System.out.println("\nYou chose scissors");
                break;
            default:
                System.out.println("\nImpossible choice");
                System.exit(0);
        }

        int PCChoice = (int) (Math.random() * 3 + 1);
        if (PCChoice == 1) {
            System.out.println("\nComputer: rock");
        } else if (PCChoice == 2) {
            System.out.println("\nComputer: paper");
        } else if (PCChoice == 3) {
            System.out.println("\nComputer: scissors");
        }

        if (!userChoice.equalsIgnoreCase("Rock") && !userChoice.equalsIgnoreCase("Paper") && !userChoice.equalsIgnoreCase("Scissors")) {
            System.out.println("\nInvalid move! Please enter Rock, Paper, or Scissors. \n\nPlease try again");
            System.exit(0);
        }

        String PCChoiceStr = Integer.toString(PCChoice);

        if (userChoice.equalsIgnoreCase("Rock")) {
            if (PCChoiceStr.equals("3")) {
                System.out.println("\nYou win!"); // Rock beats Scissors (PCChoiceStr == "3")
            } else if (PCChoiceStr.equals("1")) {
                System.out.println("\nIt's a tie!"); // Both chose Rock
            } else {
                System.out.println("\nYou lose!"); // Paper (PCChoiceStr == "2") beats Rock
            }
            System.out.println("Try again!");
        } else if (userChoice.equalsIgnoreCase("Paper")) {
            if (PCChoiceStr.equals("1")) {
                System.out.println("\nYou win!"); // Paper beats Rock (PCChoiceStr == "1")
            } else if (PCChoiceStr.equals("2")) {
                System.out.println("\nIt's a tie!"); // Both chose Paper
            } else {
                System.out.println("\nYou lose!"); // Scissors (PCChoiceStr == "3") beats Paper
            }
            System.out.println("Try again!");

        } else if (userChoice.equalsIgnoreCase("Scissors")) {
            if (PCChoiceStr.equals("2")) {
                System.out.println("\nYou win!"); // Scissors beats Paper (PCChoiceStr == "2")
            } else if (PCChoiceStr.equals("3")) {
                System.out.println("\nIt's a tie!"); // Both chose Scissors
            } else {
                System.out.println("\nYou lose!"); // Rock (PCChoiceStr == "1") beats Scissors
            }
            System.out.println("Try again!");

        } else {
            System.out.println("\nInvalid choice!");
            System.out.println("Try again!");
        }
        
    }
}
