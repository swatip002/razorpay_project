package com.inquizi.RazorpayProject.vault.repository;

import com.inquizi.RazorpayProject.vault.entity.VaultCard;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface VaultCardRepository extends JpaRepository<VaultCard, UUID> {
}
