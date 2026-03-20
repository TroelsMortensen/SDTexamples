package mountainisland;

import java.util.List;

public class Mountain
{
    private Bank bank;
    private Log log;

    public void processTransactions(List<Transaction> transactions) {
        if (transactions != null) {                                 // Base Camp
            for (Transaction t : transactions) {                    // 1000 meters
                if (t.getStatus() == Status.PENDING) {              // 2000 meters
                    if (t.getAmount() > 0) {                        // 3000 meters
                        try {                                       // 4000 meters
                            if (bank.isOpen()) {                    // The Peak 🚩
                                bank.transfer(t);
                            }
                        } catch (Exception e) {
                            log.error(e);
                        }
                    }
                }
            }
        }
    }
}
