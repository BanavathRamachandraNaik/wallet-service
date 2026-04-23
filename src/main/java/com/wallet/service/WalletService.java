package com.wallet.service;

import com.wallet.dto.WalletRequest;
import com.wallet.dto.WalletResponse;

import java.util.UUID;

public interface WalletService {

    void process(WalletRequest request);

    WalletResponse getBalance(UUID walletId);
}