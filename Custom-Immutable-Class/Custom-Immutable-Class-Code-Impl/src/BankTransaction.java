public final class BankTransaction {
    private final String transactionId;
    private final String senderAccount;
    private final String receiverAccount;
    private final double amount;


    public BankTransaction(String transactionId, String senderAccount, String receiverAccount, double amount) {
        this.transactionId = transactionId;
        this.senderAccount = senderAccount;
        this.receiverAccount = receiverAccount;
        this.amount = amount;
    }

    public double getAmount() {
        return amount;
    }

    public String getReceiverAccount() {
        return receiverAccount;
    }

    public String getSenderAccount() {
        return senderAccount;
    }

    public String getTransactionId() {
        return transactionId;
    }

    @Override
    public String toString() {
        return "BankTransaction{" +
                "transactionId='" + transactionId + '\'' +
                ", senderAccount='" + senderAccount + '\'' +
                ", receiverAccount='" + receiverAccount + '\'' +
                ", amount=" + amount +
                '}';
    }
}
