package com.learn.fingerprint_sourceafis.Services.Impl;

import com.learn.fingerprint_sourceafis.Dtos.Requests.FingerPrint.FingerprintRequest;
import com.learn.fingerprint_sourceafis.Models.FingerprintUserModel;
import com.learn.fingerprint_sourceafis.Repositories.FingerPrintRepository;
import com.learn.fingerprint_sourceafis.Services.FingerPrintService;
import com.learn.fingerprint_sourceafis.Utils.Base64Image;
import com.machinezoo.sourceafis.FingerprintImage;
import com.machinezoo.sourceafis.FingerprintMatcher;
import com.machinezoo.sourceafis.FingerprintTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FingerPrintServiceImpl implements FingerPrintService {

    @Autowired
    private FingerPrintRepository fingerPrintRepository;

    public void enroll(FingerprintRequest request) {

        byte[] imageBytes = Base64Image.decodeBase64Image(request.getImageBase64());
        FingerprintTemplate template = new FingerprintTemplate( new FingerprintImage().dpi(500).decode(imageBytes));
        FingerprintUserModel entity = new FingerprintUserModel();
        entity.setUserId(request.getUserId());
        entity.setTemplate(template.toByteArray());
        fingerPrintRepository.save(entity);

    }


    public boolean verify(FingerprintRequest request) {

        byte[] imageBytes = Base64Image.decodeBase64Image(request.getImageBase64());
        FingerprintTemplate probe = new FingerprintTemplate( new FingerprintImage().dpi(500).decode(imageBytes)
        );

        List<FingerprintUserModel> templates = fingerPrintRepository.findByUserId(request.getUserId());
        for (FingerprintUserModel entity : templates) {
            FingerprintTemplate candidate = new FingerprintTemplate(entity.getTemplate());
            double score = new FingerprintMatcher(probe).match(candidate);
            if (score > 40) {
                return true;
            }

        }
        return false;

    }



}
