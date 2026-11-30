package com.paynexa.merchantregistration.controller;


import aj.org.objectweb.asm.ClassReader;
import com.paynexa.merchantregistration.dto.MerchantRequest;
import com.paynexa.merchantregistration.dto.MerchantResponse;
import com.paynexa.merchantregistration.entity.Merchant;
import com.paynexa.merchantregistration.service.MerchantRegistrationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/merchant")
public class MerchantRegistrationController {

    @Autowired
    private MerchantRegistrationService merchantRegistrationService;

    @PostMapping("/registration")
    public ResponseEntity<MerchantResponse> saveMerchant(@RequestBody MerchantRequest merchantRequest) {

        MerchantResponse merchantResponse = merchantRegistrationService.createMerchant(merchantRequest);

        return ResponseEntity.status(HttpStatus.CREATED).body(merchantResponse);

    }
}
