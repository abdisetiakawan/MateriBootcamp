package org.example.model;

public class AstraPay implements Payment {
    private final String PROVIDER_NAME = "AstraPay";

    @Override
    public String providerName() {
        return PROVIDER_NAME;
    }

    @Override
    public String pay(Double input) {
        return "Dibayar dengan " + providerName() + " sebesar " + input;
    }
}
