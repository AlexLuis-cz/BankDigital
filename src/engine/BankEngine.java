package engine;

import exceptions.ErrorCreatingAccountException;
import exceptions.UserAccountException;
import model.Account;
import service.AuthService;
import service.DepositService;
import service.TransactionService;
import service.WithdrawalService;
import util.InputUtil;
import view.MenuBankView;

public class BankEngine {
    private final WithdrawalService withdrawalService = new WithdrawalService();
    private final DepositService depositService = new DepositService();
    private final AuthService authService = new AuthService();
    private final TransactionService transactionService = new TransactionService();

    public void showAuthenticationMenu() {
        System.out.print(MenuBankView.authenticationMenu());
        byte authOption = InputUtil.readByte();
        InputUtil.consumeLineRemainder();

        while (true) {
            switch (authOption) {
                case 1:
                    try {
                        System.out.print("Email: ");
                        String email = InputUtil.readString();

                        System.out.print("Password: ");
                        String password = InputUtil.readString();

                        Account account = authService.logIn(email, password);
                        showBankingMenu(account);
                    } catch (UserAccountException e) {
                        System.out.println(e.getMessage());
                    } catch (Exception e) {
                        System.out.println("Unexpected error: " + e.getMessage());
                    }
                    break;
                case 2:
                    try {
                        System.out.print("Name: ");
                        String name = InputUtil.readString();

                        System.out.print("Email: ");
                        String email = InputUtil.readString();

                        System.out.print("Password: ");
                        String password = InputUtil.readString();

                        Account account = authService.createAccount(name, email, password);
                        showBankingMenu(account);

                    } catch (UserAccountException | ErrorCreatingAccountException e) {
                        System.out.println(e.getMessage());
                    } catch (Exception e) {
                        System.out.println("Unexpected error: " + e.getMessage());
                    }
                    showAuthenticationMenu();
                    break;
                default:
                    System.out.println("Invalid menu option.");
                    break;
            }
        }
    }

    public void showBankingMenu(Account account) {
        byte bankingOption;

        while (true) {
            System.out.print(MenuBankView.bankingMenu());
            bankingOption = InputUtil.readByte();
            InputUtil.consumeLineRemainder();

            switch (bankingOption) {
                case 0:
                    return;
                case 1:
                    depositService.deposit(account);
                    break;
                case 2:
                    withdrawalService.withdraw(account);
                    break;
                case 3:
                    account.printStatement();
                    break;
                case 4:
                    System.out.println("Balance: " + account.getBalance());
                    break;
                case 5:
                    transactionService.transfer(account);
                    break;
                case 6:
                    if (account.getTransferKey() == null) {
                        System.out.println("No transfer key has been registered.");
                        transactionService.createTransferKey(account);
                    } else {
                        System.out.println("Registered transfer key: " + account.getTransferKey());
                    }
                    break;
                case 7:
                    return;
                default:
                    System.out.println("Invalid menu option.");
                    break;
            }
        }
    }
}
