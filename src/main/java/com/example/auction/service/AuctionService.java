package com.example.auction.service;

import com.example.auction.model.Bid;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

@Service
public class AuctionService {
    private final List<Bid> bids = new ArrayList<>();

    public synchronized Bid placeBid(Bid bid) {
        validateBid(bid);
        bids.add(new Bid(bid.getBidderName().trim(), bid.getAmount()));
        return bid;
    }

    public synchronized Optional<Bid> getHighestBid() {
        return bids.stream()
                .max(Comparator.comparing(Bid::getAmount));
    }

    private void validateBid(Bid bid) {
        if (bid == null || bid.getBidderName() == null || bid.getBidderName().isBlank()) {
            throw new IllegalArgumentException("Bidder name must not be blank");
        }
        if (bid.getAmount() == null || bid.getAmount() <= 0) {
            throw new IllegalArgumentException("Bid amount must be greater than zero");
        }
    }
}
