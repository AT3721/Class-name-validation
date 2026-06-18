package src;

import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Pattern pattern = Pattern.compile("^[CAP]\\d{4}[GHIK]$");

        String className;

        do {
            System.out.print("Enter class name: ");
            className = scanner.nextLine();
        } while (!pattern.matcher(className).matches());

        System.out.println(className + " is a valid class name!");

    }
}
