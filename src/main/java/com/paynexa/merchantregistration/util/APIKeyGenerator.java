package com.paynexa.merchantregistration.util;

import java.security.SecureRandom;
import java.util.Base64;

public class APIKeyGenerator {

    private static final SecureRandom  secureRandom = new SecureRandom();

    public static String generateKey() {
        byte[] key = new byte[32];
        secureRandom.nextBytes(key);

        return "pfx_" + Base64.getUrlEncoder()
                .withoutPadding()
                .encodeToString(key);

    }


}
