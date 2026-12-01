package com.paynexa.merchantregistration.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class MerchantResponse {


    private String merchantCode;
    private String ownerName;
    private String apiKey;
    private String status;
    private String message;

}
