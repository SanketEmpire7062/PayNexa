package com.paynexa.merchantregistration.dto;

import lombok.Data;

@Data
public class MerchantRequest {


    private String businessName;

    private String ownerName;

    private String mobileNumber;

    private String email;

    private String businessType;
}
