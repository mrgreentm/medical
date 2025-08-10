package com.jjsoft.medical.repositories;

import com.jjsoft.medical.entities.Patient;
import com.jjsoft.medical.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface PatientRepository extends JpaRepository<Patient, UUID> {
}
