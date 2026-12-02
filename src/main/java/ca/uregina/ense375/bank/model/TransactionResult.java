package ca.uregina.ense375.bank.model;

public enum TransactionResult {
    SUCCESS,
    INVALID_AMOUNT,
    INSUFFICIENT_FUNDS,
    INVALID_ACCOUNT,
    SAME_ACCOUNT
}