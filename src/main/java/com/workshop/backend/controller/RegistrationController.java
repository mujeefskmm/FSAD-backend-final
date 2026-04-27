package com.workshop.backend.controller;

import com.workshop.backend.model.Registration;
import com.workshop.backend.repository.RegistrationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/registrations")
@CrossOrigin(origins = "*")
public class RegistrationController {

    @Autowired
    private RegistrationRepository registrationRepository;

    // ✅ REGISTER USER TO WORKSHOP
    @PostMapping
    public Registration register(@RequestBody Registration registration) {

        boolean exists = registrationRepository.existsByUserIdAndWorkshopId(
                registration.getUserId(),
                registration.getWorkshopId()
        );

        if (exists) {
            throw new RuntimeException("Already registered");
        }

        return registrationRepository.save(registration);
    }

    // ✅ GET REGISTRATIONS BY USER
    @GetMapping("/{userId}")
    public List<Registration> getUserRegistrations(@PathVariable Long userId) {
        return registrationRepository.findByUserId(userId);
    }

    // 🔥 NEW: GET ALL REGISTRATIONS (FOR ADMIN DASHBOARD)
    @GetMapping
    public List<Registration> getAllRegistrations() {
        return registrationRepository.findAll();
    }

    // ✅ UNREGISTER
    @DeleteMapping
    public String unregister(@RequestParam Long userId, @RequestParam Long workshopId) {

        Registration registration = registrationRepository
                .findByUserIdAndWorkshopId(userId, workshopId);

        if (registration == null) {
            return "Registration not found";
        }

        registrationRepository.delete(registration);
        return "Unregistered successfully";
    }
}