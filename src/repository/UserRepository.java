package repository;

import model.Account;

public interface UserRepository {

    Account createAccount(String name, String email, String password);

    Account logIn(String email, String password);
}
