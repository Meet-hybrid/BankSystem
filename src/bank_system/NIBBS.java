package bank_system;

import exceptions.BankSystemExceptions;

public class NIBBS {
    private static final double INTER_BANK_FEE = 50.0; // Example fee for inter-bank transfers

    public static void transfer(Account sender, Account recipient, int amount) {
        if (sender.getBank().equals(recipient.getBank())) {
            // Intra-bank transfer, no fee
            sender.transfer(recipient, amount);
        } else {
            // Inter-bank transfer via NIBBS
            if (amount + INTER_BANK_FEE > sender.getBalance()) {
                throw new BankSystemExceptions("Insufficient balance including NIBBS fee");
            }

            sender.balance -= (amount + INTER_BANK_FEE);
            recipient.balance += amount;

            sender.transactions.add(new Transaction(sender, "NIBBS_TRANSFER_OUT", amount + (int)INTER_BANK_FEE, "Inter-bank transfer to " + recipient.getNuban() + " (fee: " + INTER_BANK_FEE + ")"));
            recipient.transactions.add(new Transaction(recipient, "NIBBS_TRANSFER_IN", amount, "Inter-bank transfer from " + sender.getNuban()));
        }
    }
}