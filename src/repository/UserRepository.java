package repository;

import model.Conta;

public interface UserRepository {

    Conta createAccount(String nome, String email, String senha);

    Conta loginRequest(String email, String senha);
}
