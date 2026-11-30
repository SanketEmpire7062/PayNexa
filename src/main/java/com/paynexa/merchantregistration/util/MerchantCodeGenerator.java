package com.paynexa.merchantregistration.util;

import java.util.UUID;

public class MerchantCodeGenerator {

    public static String generateMerchantCode() {

        return "PNX-MRC-" + UUID.randomUUID()
                .toString()
                .replace("-", "")
                .substring(0, 12)
                .toUpperCase();
    }
}
