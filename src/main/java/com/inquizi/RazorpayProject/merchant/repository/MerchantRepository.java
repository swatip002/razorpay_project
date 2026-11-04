package com.inquizi.RazorpayProject.merchant.repository;

import com.inquizi.RazorpayProject.common.enums.MerchantStatus;
import com.inquizi.RazorpayProject.merchant.entity.Merchant;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface MerchantRepository extends JpaRepository<Merchant, UUID> {
    boolean existsByEmail(String email);

    List<Merchant> findByStatus(MerchantStatus merchantStatus);
}
