package com.example.auction.model;

import java.util.Objects;

public class Bid {
    private String bidderName;
    private Double amount;

    public Bid() {
    }

    public Bid(String bidderName, Double amount) {
        this.bidderName = bidderName;
        this.amount = amount;
    }

    public String getBidderName() {
        return bidderName;
    }

    public void setBidderName(String bidderName) {
        this.bidderName = bidderName;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Bid)) return false;
        Bid bid = (Bid) o;
        return Objects.equals(bidderName, bid.bidderName) && Objects.equals(amount, bid.amount);
    }

    @Override
    public int hashCode() {
        return Objects.hash(bidderName, amount);
    }
}
