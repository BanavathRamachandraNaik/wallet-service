package com.wallet.controller;

import com.wallet.dto.*;
import com.wallet.service.WalletService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1")
public class WalletController {

    private WalletService service;

    public WalletController(WalletService service) {
        this.service = service;
    }

    @PostMapping("/wallet")
    public ResponseEntity<Void> update(@RequestBody WalletRequest request) {
        service.process(request);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/wallets/{id}")
    public ResponseEntity<WalletResponse> get(@PathVariable UUID id) {
        return ResponseEntity.ok(service.getBalance(id));
    }
}