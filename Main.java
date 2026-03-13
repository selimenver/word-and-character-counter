package ezla.com;
import java.sql.Array;
import java.util.Scanner;
import java.util.ArrayList;
public class Main{
    public static void main(String[] args){
        Scanner reader = new Scanner(System.in);
        System.out.println("enter a word.");
        String answer = reader.nextLine();

        int letters = answer.length();
        int words = answer.split(" ").length;
        System.out.println("amount of words: " + words);
        System.out.println("amount of letters: " + letters + " (spaces are included)");
    }
}

