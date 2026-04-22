package com.learn.fingerprint_sourceafis.Services;

import com.learn.fingerprint_sourceafis.Dtos.Requests.FingerPrint.FingerprintRequest;

public interface FingerPrintService {

    void enroll(FingerprintRequest request);
    boolean verify(FingerprintRequest request);

}
