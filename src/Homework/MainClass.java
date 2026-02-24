package Homework;
// Created a package name Homework. (single-line comment).

// provides arrats tio be excuated
import java.util.Arrays;
// provides commas between large numbers
import java.util.Locale;


public class MainClass {
    private static final int PI_DECIMAL = (int) 3.14159;

    /* Changed Main to name to MainClass. ( Documentation comment).*/
    static <decimal> void main(String[] args) {



     /* Used (sout ()) method to complete statements to type out content
        wanting to print. (Multi-line comment).*/
        System.out.println(" Hello!, My name is Lorenzo.");
        System.out.println(" My favorite color is Green.");
        System.out.println(" The Current year is 2026.");

        // Created Variables (Primitive data) using (int , float , char and Boolean)
        int Num = 46;
        System.out.println(" I am " + Num + " years old.");

        // floatnum is data type used to represent numbers with deimal points
        float FloatNum = 0.14986f;
        System.out.println(" My height is " + FloatNum + " meters.");

        // Primitive data used to store a single 16-bit unicode character
        char Letter = 'B';
        System.out.println(" My favorite letter is " + Letter + ".");

        // little extra  to learn how to use charArray
        char[] charArray = {'K', 'C', 'L'};
        String str = new String(charArray);
        System.out.println( " My other favorite letters are also " + Arrays.toString(charArray)+ ".");


        // Boolean for two (2) possable values: true or false.
        boolean Bool = true;
        System.out.println(" Do I like Programming? " + Bool + ".");


        //int radius = (int) 5;// radius
        //double circumference = (double) (5 * PI_DECIMAL * radius); // Calculate circumference using the constant
        int radius = 5;
        double area = Math.PI * radius * radius ;
        System.out.println(" The area of a circle with radius " + radius + " is: " + area +".");


        // simple System.out.println
        System.out.println(" The person's name is Sarah.");


        // used import java.util.Locale; to get the proper 1,500,000 results.
        long population = 1500000L;
        String formatted = String.format(Locale.US, "%,d", population);
        System.out.println(" The population of the city is " + formatted + ".");

        // Used \u00B0 to create a degree symbol
        double Temp = 23.5;
        char degreesSymbol = '\u00B0';
        System.out.println(" The temperature is " + Temp + "" + degreesSymbol +" c.");


        System.out.println(" Is the person a student? " + Bool + ".");





    }
}