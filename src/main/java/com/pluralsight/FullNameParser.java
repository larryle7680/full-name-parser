package com.pluralsight;
import java.util.Scanner;

public class FullNameParser {
    //creating a scanner
    static Scanner theScanner = new Scanner(System.in);

    public static void main(String[] args) {

        //Prompt the user to input their full name
        System.out.println("===Please Input Your Name===\n");

        //Ask the question and store their answer
        System.out.println("Please enter your full name");
        String fullName = theScanner.nextLine();

        String[] splitName = fullName.split(" ");
        if(splitName.length == 3){
            String firstName = splitName[0];
            String middleName = splitName[1];
            String lastName = splitName[2];
            System.out.println("First name: " + firstName);
            System.out.println("Middle name: " + middleName);
            System.out.println("Last name: " + lastName);
        }
        if(splitName.length == 2){
            String firstName = splitName[0];
            String lastName = splitName[1];
            System.out.println("First name: " + firstName);
            System.out.println("Middle name: (none)");
            System.out.println("Last name: " + lastName);
        }

    }
    public static void nameParser(){
        System.out.println("===Please Enter Your Full Name: ");

        String fullName = theScanner.nextLine();

        String[] splitName = fullName.split(" ");
        if(splitName.length == 3){
            String firstName = splitName[0];
            String middleName = splitName[1];
            String lastName = splitName[2];
            System.out.println("First name: " + firstName);
            System.out.println("Middle name: " + middleName);
            System.out.println("Last name: " + lastName);
        }
        if(splitName.length == 2){
            String firstName = splitName[0];
            String lastName = splitName[1];
            System.out.println("First name: " + firstName);
            System.out.println("Middle name: (none)");
            System.out.println("Last name: " + lastName);
        }

    }
    public static void nameParser2(){

        System.out.println("Please Enter Your Full Name");
        String fullName = theScanner.nextLine();

        String[] splitName = fullName.split(" ");
        if(splitName.length == 3){
            String firstName = splitName[0];
            String middleName = splitName[1];
            String lastName = splitName[2];
            System.out.println("First Name: " + firstName);
            System.out.println("Middle Name: " + middleName);
            System.out.println("Last Name: " + lastName);
        }
        if(splitName.length == 2){
            String firstName = splitName[0];
            String lastName = splitName[1];
            System.out.println("First Name: " + firstName);
            System.out.println("Middle Name: (none)" );
            System.out.println("Last Name: " + lastName);

        }
    }






}
