package com.wallet.service.impl;

import com.wallet.dto.*;
import com.wallet.entity.Wallet;
import com.wallet.exception.*;
import com.wallet.repository.WalletRepository;
import com.wallet.service.WalletService;

import org.springframework.stereotype.Service;
import jakarta.transaction.Transactional;

import java.math.BigDecimal;
import java.util.UUID;

@Service
public class WalletServiceImpl implements WalletService {

    private final WalletRepository repository;

    public WalletServiceImpl(WalletRepository repository) {
        this.repository = repository;
    }

    @Override
    @Transactional
    public void process(WalletRequest request) {

        // ✅ FIX: create wallet if not exists
        Wallet wallet = repository.findByIdForUpdate(request.getWalletId())
                .orElseGet(() -> {
                    Wallet newWallet = new Wallet();
                    newWallet.setId(request.getWalletId());
                    newWallet.setBalance(BigDecimal.ZERO);
                    return repository.save(newWallet);
                });

        // ✅ Safety checks
        if (request.getAmount() == null || request.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero");
        }

        if (request.getOperationType() == null) {
            throw new IllegalArgumentException("Operation type is required");
        }

        switch (request.getOperationType()) {

            case DEPOSIT:
                wallet.setBalance(wallet.getBalance().add(request.getAmount()));
                break;

            case WITHDRAW:
                if (wallet.getBalance().compareTo(request.getAmount()) < 0) {
                    throw new InsufficientBalanceException("Insufficient funds");
                }
                wallet.setBalance(wallet.getBalance().subtract(request.getAmount()));
                break;
        }
    }

    @Override
    public WalletResponse getBalance(UUID walletId) {

        Wallet wallet = repository.findById(walletId)
                .orElseThrow(() -> new WalletNotFoundException("Wallet not found"));

        return new WalletResponse(wallet.getId(), wallet.getBalance());
    }
}