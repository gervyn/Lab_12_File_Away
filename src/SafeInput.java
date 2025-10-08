import java.util.Scanner;
import java.util.regex.Pattern;

public class SafeInput {

    public static String getNonZeroLenString(Scanner in, String prompt) {
        String input;
        do {
            System.out.print(prompt + ": ");
            input = in.nextLine().trim();
            if (input.isEmpty()) {
                System.out.println("Input cannot be blank. Try again.");
            }
        } while (input.isEmpty());
        return input;
    }

    public static String getRegExString(Scanner in, String prompt, String pattern) {
        String input;
        Pattern p = Pattern.compile(pattern);
        while (true) {
            System.out.print(prompt + ": ");
            input = in.nextLine().trim();
            if (p.matcher(input).matches()) {
                return input;
            }
            System.out.println("Invalid format. Try again.");
        }
    }

    public static int getInt(Scanner in, String prompt) {
        while (true) {
            System.out.print(prompt + ": ");
            String line = in.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException ex) {
                System.out.println("Please enter a whole number. Try again.");
            }
        }
    }

    public static boolean getYNConfirm(Scanner in, String prompt) {
        while (true) {
            System.out.print(prompt + " ");
            String line = in.nextLine().trim();
            if (line.equalsIgnoreCase("Y")) return true;
            if (line.equalsIgnoreCase("N")) return false;
            System.out.println("Please enter Y or N.");
        }
    }
}
