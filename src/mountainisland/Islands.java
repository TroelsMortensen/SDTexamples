package mountainisland;

import java.util.List;

public class Islands
{
    private Bank bank;
    private Log log;

    public void processTransactions(List<Transaction> transactions) {
        if (transactions == null) return; // Keep it flat

        for (Transaction t : transactions) {
            processSingleTransaction(t);
        }
    }

    private void processSingleTransaction(Transaction t) {
        if (t.getStatus() != Status.PENDING) return; // Guard clause
        if (t.getAmount() <= 0) return;              // Guard clause

        executeTransfer(t);
    }

    private void executeTransfer(Transaction t) {
        try {
            if (bank.isOpen()) {
                bank.transfer(t);
            }
        } catch (Exception e) {
            log.error(e);
        }
    }
}
