package service;

import engine.BankEngine;
import exceptions.UserFoundedException;
import model.Banco;
import model.Conta;
import repository.UserRepository;

public class AuthService implements UserRepository {
    private static final BankEngine BANK_ENGINE = new BankEngine();
    private static final Banco BANCO = new Banco();

    @Override
    public Conta createAccount(String nome, String email, String senha) {
        if(BANCO.getContas().isEmpty()){
            Conta conta = new Conta(nome,email,senha);
            BANCO.setContas(conta);
            return conta;
        }

        for (int i = 0; i < BANCO.getContas().size(); i++) {
            if(BANCO.getContas().get(i).getEmail().equals(email)){
                throw new UserFoundedException("email is have create");
            }
        }

        Conta conta = new Conta(nome,email,senha);
        BANCO.setContas(conta);
        return conta;
    }

    @Override
    public Conta loginRequest(String email, String senha) {
        if (BANCO.getContas().isEmpty()){
            throw new UserFoundedException("This email already exists");
        }

        for (Conta value : BANCO.getContas()){

            if (value.getEmail().equals(email) && value.getSenha().equals(senha)){
                return value;
            }
        }

        throw new UserFoundedException("This email already exists");
    }

    public static Banco getBANCO() {
        return BANCO;
    }
}
