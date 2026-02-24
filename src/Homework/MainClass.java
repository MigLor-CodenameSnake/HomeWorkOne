package Homework;
// Created a package name Homework. (single-line comment).

import  java.util.Scanner;
import java.util.Locale;

import static java.lang.Math.PI;



public class MainClass {
    private static final int PI_DECIMAL = (int) 3.14159;

    /* Changed Main to name to MainClass. ( Documentation comment).*/
    static <decimal> void main(String[] args) {



     /* Used (sout ()) method to complete statements to type out content
    wanting to print. (Multi-line comment).*/
        System.out.println(" Hello!, My name is Lorenzo.");
        System.out.println(" My favorite color is Green.");
        System.out.println(" The Current year is 2026.");

        // Created Variables (Primitive data) using (int , float , char and Boolean) to
        int Num = 46;
        System.out.println(" I am " + Num + " years old.");

        float FloatNum = 0.14986f;
        System.out.println(" My height is " + FloatNum + " meters.");

        char MyLetter = 'B';
        System.out.println(" My favorite letter is " + MyLetter + ".");

        boolean MyBool = true;
        System.out.println(" Do I like Programming? " + MyBool + ".");





       /* Circle setCircle = new circle();
        circle.setRadius(3.14159F);
        circle.setCircumference(5);
        circle.calculateArea();

        circle.display();

        System.out.println( "The area of the circle with " + radius() + " is:" + area (),"."); */


        System.out.println(" The person's name is Sarah.");

        long population = 1500000L;
        String formatted = String.format(Locale.US, "%,d", population);
        System.out.println(" The population of the city is " + formatted + ".");

        double Temp = 23.5;
        System.out.println(" The temperature is " + Temp + " degrees Celsius.");

        System.out.println(" Is the person a student? " + MyBool + ".");


        //int radius = (int) 5;// radius for a circle
        //double circumference = (double) (5 * PI_DECIMAL * radius); // Calculate circumference using the constant
        double radius = 5;
        double area = Math.PI * radius * radius ;
        System.out.println(" The area of a circle with radius " + radius + " is: " + area +".");


    }
}