package com.learn.fingerprint_sourceafis.Utils;
import lombok.experimental.UtilityClass;

import java.util.Base64;

@UtilityClass
public class Base64Image {

    public byte[] decodeBase64Image(String base64) {

        // remove prefix if exists
        if (base64.contains(",")) {
            base64 = base64.split(",")[1];
        }
        return Base64.getDecoder().decode(base64);

    }
}
