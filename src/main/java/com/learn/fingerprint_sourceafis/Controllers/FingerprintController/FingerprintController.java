package com.learn.fingerprint_sourceafis.Controllers.FingerprintController;

import com.learn.fingerprint_sourceafis.Dtos.Requests.FingerPrint.FingerprintRequest;
import com.learn.fingerprint_sourceafis.Services.FingerPrintService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/fingerprint")
public class FingerprintController {

    @Autowired
    private FingerPrintService fingerPrintService;

    @PostMapping("/enroll")
    public String enroll(@RequestParam FingerprintRequest request) {

        fingerPrintService.enroll(request);
        return "Enrolled successfully";

    }

//    @PostMapping("/verify")
//    public boolean verify(@RequestParam String userId, @RequestParam MultipartFile file) throws Exception {
//
//        return engine.verify(userId, file.getBytes());
//
//    }
//
//    @PostMapping("/identify")
//    public String identify(@RequestParam MultipartFile file) throws Exception {
//
//        return engine.identify(file.getBytes());
//
//    }


}