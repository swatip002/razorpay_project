package com.inquizi.RazorpayProject.merchant.service.impl;

import com.inquizi.RazorpayProject.common.enums.MerchantStatus;
import com.inquizi.RazorpayProject.common.enums.UserRole;
import com.inquizi.RazorpayProject.common.exception.DuplicateResourceException;
import com.inquizi.RazorpayProject.merchant.dto.request.MerchantSignupRequest;
import com.inquizi.RazorpayProject.merchant.dto.response.MerchantResponse;
import com.inquizi.RazorpayProject.merchant.entity.AppUser;
import com.inquizi.RazorpayProject.merchant.entity.Merchant;
import com.inquizi.RazorpayProject.merchant.repository.AppUserRepository;
import com.inquizi.RazorpayProject.merchant.repository.MerchantRepository;
import com.inquizi.RazorpayProject.merchant.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final MerchantRepository merchantRepository;
    private final AppUserRepository appUserRepository;

    @Override
    public MerchantResponse signup(MerchantSignupRequest request) {
        if(merchantRepository.existsByEmail(request.email())) {
            throw new DuplicateResourceException(
                    "DUPLICATE_MERCHANT_EMAIL",
                    "Merchant with email already exists: " + request.email());
        }
        Merchant merchant = Merchant.builder()
                .businessName(request.businessName())
                .businessType(request.businessType())
                .name(request.name())
                .email(request.email())
                .status(MerchantStatus.PENDING_KYC)
                .build();
        merchant = merchantRepository.save(merchant);

        AppUser appUser = AppUser.builder()
                .email(request.email())
                .merchant(merchant)
                .passwordHash(request.password()) // TODO: encrypt using Bcrypt
                .role(UserRole.OWNER)
                .build();
        appUserRepository.save(appUser);

        return new MerchantResponse(merchant.getId(), merchant.getName(),
                merchant.getEmail(), merchant.getBusinessName(),
                merchant.getBusinessType(), merchant.getStatus());
    }
}
