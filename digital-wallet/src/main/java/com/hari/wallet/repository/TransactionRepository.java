package com.hari.wallet.repository;
import com.hari.wallet.entity.Transaction; import org.springframework.data.domain.*; import org.springframework.data.jpa.repository.JpaRepository;
public interface TransactionRepository extends JpaRepository<Transaction,Long>{Page<Transaction> findByWalletUserIdOrderByCreatedAtDesc(Long userId,Pageable pageable);}
