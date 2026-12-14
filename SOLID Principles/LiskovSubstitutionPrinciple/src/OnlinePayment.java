interface OnlinePayment extends OrderPayment {
    void processOnlinePayment(double amount);
}