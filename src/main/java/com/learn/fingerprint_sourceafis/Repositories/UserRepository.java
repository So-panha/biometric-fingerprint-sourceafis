package com.learn.fingerprint_sourceafis.Repositories;

import com.learn.fingerprint_sourceafis.Models.UserModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<UserModel, Integer> {
}
