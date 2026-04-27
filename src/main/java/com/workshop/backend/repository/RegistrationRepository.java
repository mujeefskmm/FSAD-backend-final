package com.workshop.backend.repository;

import com.workshop.backend.model.Registration;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface RegistrationRepository extends JpaRepository<Registration, Long> {

    boolean existsByUserIdAndWorkshopId(Long userId, Long workshopId);

    List<Registration> findByUserId(Long userId);

    // ✅ for unregister
    Registration findByUserIdAndWorkshopId(Long userId, Long workshopId);
}