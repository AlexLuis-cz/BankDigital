package util;

import java.util.InputMismatchException;
import java.util.Scanner;

public class InputUtil {
    private static final Scanner SCANNER = new Scanner(System.in);

    public static String readString() {
        return SCANNER.nextLine();
    }

    public static byte readByte() {
        try {
            return SCANNER.nextByte();
        } catch (InputMismatchException e) {
            return 0;
        }
    }

    public static String consumeLineRemainder() {
        return SCANNER.nextLine();
    }

    public static double readDouble(String prompt) {
        System.out.print(prompt);
        return SCANNER.nextDouble();
    }
}
