package com.inquizi.RazorpayProject.merchant.service.impl;

import com.inquizi.RazorpayProject.common.enums.MerchantStatus;
import com.inquizi.RazorpayProject.common.enums.UserRole;
import com.inquizi.RazorpayProject.common.exception.DuplicateResourceException;
import com.inquizi.RazorpayProject.common.exception.ResourceNotFoundException;
import com.inquizi.RazorpayProject.merchant.dto.request.LoginRequest;
import com.inquizi.RazorpayProject.merchant.dto.request.MerchantSignupRequest;
import com.inquizi.RazorpayProject.merchant.dto.response.LoginResponse;
import com.inquizi.RazorpayProject.merchant.dto.response.MerchantResponse;
import com.inquizi.RazorpayProject.merchant.entity.AppUser;
import com.inquizi.RazorpayProject.merchant.entity.Merchant;
import com.inquizi.RazorpayProject.merchant.mapper.MerchantMapper;
import com.inquizi.RazorpayProject.merchant.repository.AppUserRepository;
import com.inquizi.RazorpayProject.merchant.repository.MerchantRepository;
import com.inquizi.RazorpayProject.merchant.security.JwtUtil;
import com.inquizi.RazorpayProject.merchant.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final MerchantRepository merchantRepository;
    private final AppUserRepository appUserRepository;
    private final MerchantMapper merchantMapper;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;

    @Override
    public MerchantResponse signup(MerchantSignupRequest request) {
        if(merchantRepository.existsByEmail(request.email())) {
            throw new DuplicateResourceException(
                    "DUPLICATE_MERCHANT_EMAIL",
                    "Merchant with email already exists: " + request.email());
        }
        Merchant merchant = merchantMapper.toEntityFromSignupRequest(request);
        merchant.setStatus(MerchantStatus.PENDING_KYC);
        merchant = merchantRepository.save(merchant);

        AppUser appUser = AppUser.builder()
                .email(request.email())
                .merchant(merchant)
                .passwordHash(passwordEncoder.encode(request.password()))
                .role(UserRole.OWNER)
                .build();
        appUserRepository.save(appUser);

        return merchantMapper.toResponse(merchant);
    }

    @Override
    public LoginResponse login(LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.email(), request.password())
        );

        AppUser appUser = appUserRepository.findByEmail(request.email())
                .orElseThrow(()->new ResourceNotFoundException("User",request.email()));
        String token = jwtUtil.generateAccessToken(request.email(), appUser.getMerchant().getId(), appUser.getRole().toString());

        return new LoginResponse(token);
    }
}
