package org.example.model;

public class DokuPay implements Payment {
    private final String PROVIDER_NAME = "DokuPay";

    @Override
    public String providerName() {
        return PROVIDER_NAME;
    }

    @Override
    public String pay(Double input) {
        return "Dibayar dengan " + providerName() + " sebesar " + input;
    }
}
