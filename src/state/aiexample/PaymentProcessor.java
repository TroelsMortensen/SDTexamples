package state.aiexample;

import java.util.HashMap;
import java.util.Map;

public class PaymentProcessor
{
    private final Map<String, PaymentHandler> handlers;

    public PaymentProcessor()
    {
        handlers = new HashMap<>();
        handlers.put("CreditCard", new CreditCardPaymentHandler());
        handlers.put("GooglePay", new GooglePayPaymentHandler());
        handlers.put("MobilePay", new MobilePayPaymentHandler());
        handlers.put("PayPal", new PayPalPaymentHandler());
    }

    public void processPayment(String paymentType, PaymentInfo info)
    {
        PaymentHandler handler = handlers.get(paymentType);
        if (handler == null)
        {
            throw new IllegalArgumentException("Invalid payment type: " + paymentType);
        }
        handler.process(info);
    }
}

record PaymentInfo(String type)
{
};
