package com.paynexa.merchantregistration.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class MerchantResponse {


    private Long id;

    private String merchantCode;

    private String businessName;

    private String ownerName;

    private String mobileNumber;

    private String email;

    private String businessType;

    private String status;

    private Boolean mobileVerified;

    private Boolean emailVerified;

    private String apiKey;

    private  String messege;

    private LocalDateTime creationDate;

    private LocalDateTime updateDate;

}
