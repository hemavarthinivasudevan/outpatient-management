package com.examly.springapp.service;

import com.examly.springapp.model.Patient;
import org.springframework.data.domain.Page;
import java.util.List;

public interface PatientService {
    Patient addPatient(Patient patient);
    List<Patient> getAllPatients();
    Patient getPatientById(Long id);
    Patient updatePatient(Long id, Patient patient);
    boolean deletePatient(Long id);
    // Added for Day 9 Pagination support
    Page<Patient> getPatientsWithPagination(int pageNo, int pageSize, String sortBy);
}

