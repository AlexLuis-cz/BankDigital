package engine;

import exceptions.ErrorCreatingAccountException;
import exceptions.UserFoundedException;
import model.Conta;
import service.AuthService;
import service.DepositService;
import service.SaqueService;
import service.TransactionService;
import util.InputUtil;

public class BankEngine {
    private final SaqueService SAQUE_SERVICE = new SaqueService();
    private final DepositService DEPOSIT_SERVICE = new DepositService();
    private final AuthService AUTH_SERVICE = new AuthService();
    private final TransactionService TRANSACTION_SERVICE = new TransactionService();

    public void menu() {
        InputUtil.printMenuAccount();

        byte esc = InputUtil.readByte();
        InputUtil.breakLine();

        switch (esc) {
            case 1:
                try {
                    System.out.print("Email:");
                    String email = InputUtil.readString();

                    System.out.print("Senha:");
                    String senha = InputUtil.readString();

                    Conta conta = AUTH_SERVICE.loginRequest(email, senha);
                    menuBank(conta);
                } catch (UserFoundedException e) {
                    System.out.println(e.getMessage());
                } catch (Exception e) {
                    System.out.println("unexpected error:" + e.getMessage());
                }
                menu();
                break;
            case 2:
                try {
                    System.out.print("Nome:");
                    String nome = InputUtil.readString();

                    System.out.print("Email:");
                    String email = InputUtil.readString();

                    System.out.print("Senha:");
                    String senha = InputUtil.readString();

                    Conta conta = AUTH_SERVICE.createAccount(nome, email, senha);
                    menuBank(conta);

                } catch (UserFoundedException | ErrorCreatingAccountException e) {
                    System.out.println(e.getMessage());
                } catch (Exception e) {
                    System.out.println("unexpected error:" + e.getMessage());
                }
                menu();
                break;
            default:
                System.out.println("Invalid value");
                menu();
                break;
        }
    }

    public void menuBank(Conta conta) {
        byte menuOpt = 1;
        while (true) {
            InputUtil.printMenuBank();
            menuOpt = InputUtil.readByte();
            InputUtil.breakLine();

            switch (menuOpt) {
                case 0:
                 System.exit(0);
                case 1:
                    //Deposito
                    DEPOSIT_SERVICE.depositar(conta);
                    break;
                case 2:
                    //Saque
                    SAQUE_SERVICE.lootMoney(conta);
                    break;
                case 3:
                    //Extrato
                    conta.getExtrato();
                    break;
                case 4:
                    //Saldo
                    System.out.println("Saldo:" + conta.getSaldo());
                    break;
                case 5:
                    //Transferencia
                    TRANSACTION_SERVICE.transfer(conta);
                    break;
                case 6:
                    if (conta.getChaveTransacao() == null) {
                        System.out.println("Sem Chaves cadastradas.");
                        TRANSACTION_SERVICE.creatKey(conta);
                    } else {
                        System.out.println("Chave de transação cadastrada:" + conta.getChaveTransacao());
                    }
                    break;
                case 7:
                    //logout
                    menu();
                    break;
                default:
                    System.out.println("invalid option");
                    menuBank(conta);
                    break;
            }
        }
    }
}
