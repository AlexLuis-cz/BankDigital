package service;

import engine.BankEngine;
import model.Banco;
import model.Conta;
import model.Payments;
import util.InputUtil;

public class TransactionService implements Payments {
    private final static BankEngine bankEngine = new BankEngine();

    public void creatKey(Conta conta) {
        InputUtil.breakLine();

        System.out.println("Nova chave de transação:");
        String newKey = InputUtil.readString();
        conta.setChaveTransacao(newKey);

        bankEngine.menuBank(conta);
    }

    @Override
    public void transfer(Conta conta) {
        Banco BANCO = AuthService.getBANCO();

        InputUtil.breakLine();

        System.out.println("Digite a chave pix:");
        String chaveDestinatario = InputUtil.readString();

        for (Conta destinatario : BANCO.getContas()) {
            if (BANCO.getContas().isEmpty()) return;

            if (chaveDestinatario.equals(destinatario.getChaveTransacao())) {
                double valor = InputUtil.readValorTransfer("valor transferencia:");

                //caso o valor digitado seja negativo ou 0
                if (valor <= 0) {
                    System.out.println("Valor invalido");
                    transfer(conta);
                }

                if (conta.getSaldo() >= valor || conta.getChequeContaCorrente() >= valor) {
                    conta.setSaldo(conta.getSaldo() - valor);
                    destinatario.setSaldo(destinatario.getSaldo() + valor);
                    bankEngine.menuBank(conta);
                }
            }
        }
        System.out.println("Usuario não encontrado");
        bankEngine.menuBank(conta);
    }
}
