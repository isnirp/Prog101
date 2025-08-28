package com.coding101.bank;

/*
* Class is a blueprint of an object
* It has properties
* It has methods (functions)
* */
// package modifier
 public class BankAccount {
    // this is a property or attribute of a bank account
    private String accountNumber;
    private String accountBalance;

    // constructor: it allows one to build an object
    // an object is an instance of a class
    public BankAccount(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    // every class has a default constructor
    public BankAccount() {

    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getAccountNumber() {
        return this.accountNumber;
    }

    public String getAccountBalance() {
        return accountBalance;
    }

    public void setAccountBalance(String accountBalance) {
        this.accountBalance = accountBalance;
    }

}
