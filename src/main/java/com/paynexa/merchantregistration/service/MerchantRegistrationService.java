package com.paynexa.merchantregistration.service;


import com.paynexa.merchantregistration.dto.MerchantRequest;
import com.paynexa.merchantregistration.dto.MerchantResponse;
import com.paynexa.merchantregistration.entity.Merchant;
import com.paynexa.merchantregistration.repository.MerchantRepository;
import com.paynexa.merchantregistration.util.APIKeyGenerator;
import com.paynexa.merchantregistration.util.MerchantCodeGenerator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MerchantRegistrationService {

    @Autowired
    private MerchantRepository merchantRepository;

    public MerchantResponse createMerchant (MerchantRequest  merchantRequest){

        if (merchantRepository.existsByEmail(merchantRequest.getEmail())) {
            throw new RuntimeException("Email is already registered.");
        }

        if (merchantRepository.existsByMobileNumber(merchantRequest.getMobileNumber())) {
            throw new RuntimeException("Mobile number is already registered.");
        }

        String apiKey = APIKeyGenerator.generateKey();



        String merchantCode = MerchantCodeGenerator.generateMerchantCode();
        Merchant merchant = new Merchant();

        merchant.setBusinessName(merchantRequest.getBusinessName());
        merchant.setOwnerName(merchantRequest.getOwnerName());
        merchant.setEmail(merchantRequest.getEmail());
        merchant.setMobileNumber(merchantRequest.getMobileNumber());
        merchant.setBusinessType(merchantRequest.getBusinessType());
        merchant.setApiKey(apiKey);

        // Merchant details
        merchant.setMerchantCode(merchantCode);
        merchant.setStatus("PENDING");

        // Verification status
        merchant.setMobileVerified(false);
        merchant.setEmailVerified(false);

        Merchant savedMerchant = merchantRepository.save(merchant);

        return MerchantResponse.builder()
                .merchantCode(savedMerchant.getMerchantCode())
                .ownerName(savedMerchant.getBusinessName())
                .apiKey(savedMerchant.getApiKey())
                .status(savedMerchant.getStatus())
                .messege("Merchant registered successfully. Awaiting admin approval.")
                .build();



    }




}
