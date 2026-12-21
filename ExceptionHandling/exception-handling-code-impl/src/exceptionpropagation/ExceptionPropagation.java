package exceptionpropagation;

public class ExceptionPropagation {
    public void exceptionPropagationAction()
    {
        TransferService service = new TransferService();

        try {
            service.transferMoney(999);

        } catch (AccountNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }
}
