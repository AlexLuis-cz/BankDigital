package view;

import java.util.Locale;
import java.util.ResourceBundle;

public class MenuBankView {
    private static final ResourceBundle MESSAGES = ResourceBundle.getBundle("messages", Locale.getDefault());

    public static String bankingMenu() {
        return MESSAGES.getString("menu.bank.user");
    }

    public static String authenticationMenu() {
        return MESSAGES.getString("menu.bank.auth");
    }
}
