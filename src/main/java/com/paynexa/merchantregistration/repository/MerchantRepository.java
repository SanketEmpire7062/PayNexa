package com.paynexa.merchantregistration.repository;

import com.paynexa.merchantregistration.entity.Merchant;
import jakarta.persistence.Id;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MerchantRepository extends JpaRepository<Merchant, Integer> {

    boolean existsByMobileNumber(String mobileNumber);

    boolean existsByEmail(String email);

}
