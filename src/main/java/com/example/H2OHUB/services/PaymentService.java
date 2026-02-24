package com.example.H2OHUB.services;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import java.util.UUID;


@Service
public class PaymentService {

    @Value("${payfast.merchantId}")
    private String merchantId;

    @Value("${payfast.merchantKey}")
    private String merchantKey;

    @Value("${ozow.siteCode}")
    private String ozowSiteCode;

    @Value("${ozow.privateKey}")
    private String ozowPrivateKey;

    public String createPayfastPayment() {

        String url = "https://sandbox.payfast.co.za/eng/process?";

        String payment = url +
                "merchant_id=" + merchantId +
                "&merchant_key=" + merchantKey +
                "&amount=50.00" +
                "&item_name=H2OHub Order" +
                "&return_url=http://localhost:8080/success.html" +
                "&cancel_url=http://localhost:8080/failure.html";

        return payment;
    }

    public String createOzowPayment() {

        String amount = "50.00";
        String currency = "ZAR";
        String transactionReference = UUID.randomUUID().toString();

        String url = "https://pay.ozow.com/?siteCode=" + ozowSiteCode +
                "&amount=" + amount +
                "&currencyCode=" + currency +
                "&transactionReference=" + transactionReference +
                "&successUrl=http://localhost:8080/success.html" +
                "&cancelUrl=http://localhost:8080/failure.html";

        return url;
    }
}
