package com.learn.fingerprint_sourceafis.Repositories;

import com.learn.fingerprint_sourceafis.Models.FingerprintUserModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FingerPrintRepository extends JpaRepository<FingerprintUserModel, Integer> {

    List<FingerprintUserModel> findByUserId(Integer userId);

}
