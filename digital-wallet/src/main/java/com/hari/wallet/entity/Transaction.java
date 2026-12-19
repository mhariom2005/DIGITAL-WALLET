package com.hari.wallet.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;

@Entity @Table(name="wallet_transactions",indexes={@Index(name="idx_tx_wallet_created",columnList="wallet_id,created_at"),@Index(name="idx_tx_reference",columnList="reference")})
public class Transaction {
 public enum Type { DEPOSIT, WITHDRAWAL, TRANSFER_IN, TRANSFER_OUT }
 public enum Status { SUCCESS }
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false) @JoinColumn(name="wallet_id",nullable=false) private Wallet wallet;
 @Column(nullable=false,precision=19,scale=2) private BigDecimal amount;
 @Enumerated(EnumType.STRING) @Column(nullable=false,length=20) private Type type;
 @Enumerated(EnumType.STRING) @Column(nullable=false,length=20) private Status status=Status.SUCCESS;
 @Column(nullable=false,length=80) private String reference;
 @Column(length=250) private String description;
 @Column(nullable=false) private Instant createdAt=Instant.now();
 protected Transaction(){}
 public Transaction(Wallet wallet,BigDecimal amount,Type type,String reference,String description){this.wallet=wallet;this.amount=amount;this.type=type;this.reference=reference;this.description=description;}
 public Long getId(){return id;} public Wallet getWallet(){return wallet;} public BigDecimal getAmount(){return amount;} public Type getType(){return type;} public Status getStatus(){return status;} public String getReference(){return reference;} public String getDescription(){return description;} public Instant getCreatedAt(){return createdAt;}
}
