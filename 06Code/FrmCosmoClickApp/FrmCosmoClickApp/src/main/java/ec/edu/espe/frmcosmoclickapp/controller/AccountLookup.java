package ec.edu.espe.frmcosmoclickapp.controller;

import ec.edu.espe.frmcosmoclickapp.model.Account;
import java.util.ArrayList;

/**
 * Finds the account that owns a saved record. If the account was deleted, a
 * placeholder is returned so old appointments and sales still show their name.
 *
 * @author Verónica Ruiz, Code Crafters, @ESPE
 */
public class AccountLookup {

    private AccountLookup() {
    }

    public static Account byUsername(ArrayList<Account> accounts, String username, String fullName) {
        for (Account account : accounts) {
            if (account.getUsername().equalsIgnoreCase(username)) {
                return account;
            }
        }
        return new Account(fullName == null ? username : fullName, "", "", username, "",
                Account.ROLE_CUSTOMER);
    }
}
