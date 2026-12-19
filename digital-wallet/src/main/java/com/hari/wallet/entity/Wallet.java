package com.hari.wallet.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;

@Entity @Table(name="wallets", indexes=@Index(name="idx_wallet_user",columnList="user_id",unique=true))
public class Wallet {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @OneToOne(optional=false) @JoinColumn(name="user_id",nullable=false,unique=true) private AppUser user;
 @Column(nullable=false,precision=19,scale=2) private BigDecimal balance=BigDecimal.ZERO.setScale(2);
 @Version private Long version;
 @Column(nullable=false) private Instant createdAt=Instant.now();
 protected Wallet(){} public Wallet(AppUser user){this.user=user;}
 public Long getId(){return id;} public AppUser getUser(){return user;} public BigDecimal getBalance(){return balance;} public Long getVersion(){return version;}
 public void credit(BigDecimal amount){balance=balance.add(amount);}
 public void debit(BigDecimal amount){if(balance.compareTo(amount)<0)throw new IllegalArgumentException("Insufficient wallet balance");balance=balance.subtract(amount);}
}
