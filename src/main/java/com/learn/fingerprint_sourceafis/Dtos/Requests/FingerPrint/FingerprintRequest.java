package com.learn.fingerprint_sourceafis.Dtos.Requests.FingerPrint;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class FingerprintRequest {

    private Integer userId;
    private String imageBase64;

}
