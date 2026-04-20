package org.example.model;

public interface Payment {
    String providerName();

    String pay(Double input);
}
