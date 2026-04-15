package com.example.auction.controller;

import com.example.auction.model.Bid;
import com.example.auction.service.AuctionService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/bids")
public class AuctionController {
    private final AuctionService auctionService;

    public AuctionController(AuctionService auctionService) {
        this.auctionService = auctionService;
    }

    @PostMapping
    public ResponseEntity<Bid> placeBid(@RequestBody Bid bid) {
        Bid savedBid = auctionService.placeBid(bid);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedBid);
    }

    @GetMapping("/highest")
    public ResponseEntity<Bid> getHighestBid() {
        return auctionService.getHighestBid()
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.noContent().build());
    }
}
