package com.hari.wallet.entity;

import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.*;

class WalletTest {
    @Test void debitRejectsInsufficientFunds() {
        AppUser user = new AppUser("Test User", "test@example.com", "hash");
        Wallet wallet = new Wallet(user);
        wallet.credit(new BigDecimal("20.00"));
        assertThrows(IllegalArgumentException.class, () -> wallet.debit(new BigDecimal("20.01")));
        assertEquals(new BigDecimal("20.00"), wallet.getBalance());
    }

    @Test void creditAndDebitUpdateBalance() {
        Wallet wallet = new Wallet(new AppUser("Test User", "test@example.com", "hash"));
        wallet.credit(new BigDecimal("100.00"));
        wallet.debit(new BigDecimal("35.50"));
        assertEquals(new BigDecimal("64.50"), wallet.getBalance());
    }
}
