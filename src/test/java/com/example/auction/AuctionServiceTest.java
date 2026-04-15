package com.example.auction;

import com.example.auction.model.Bid;
import com.example.auction.service.AuctionService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class AuctionServiceTest {
    private AuctionService auctionService;

    @BeforeEach
    void setUp() {
        auctionService = new AuctionService();
    }

    @Test
    @DisplayName("Place bid and return highest bid correctly")
    void shouldReturnHighestBidAfterMultipleBids() {
        auctionService.placeBid(new Bid("Alice", 150.0));
        auctionService.placeBid(new Bid("Bob", 200.0));
        auctionService.placeBid(new Bid("Charlie", 175.0));

        Optional<Bid> highestBid = auctionService.getHighestBid();

        assertTrue(highestBid.isPresent());
        assertEquals("Bob", highestBid.get().getBidderName());
        assertEquals(200.0, highestBid.get().getAmount());
    }

    @Test
    @DisplayName("Return empty when no bids have been placed")
    void shouldReturnEmptyWhenNoBids() {
        Optional<Bid> highestBid = auctionService.getHighestBid();

        assertTrue(highestBid.isEmpty());
    }
}
