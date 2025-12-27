// File: src/main/java/com/examly/springapp/service/DoctorService.java
package com.examly.springapp.service;

import com.examly.springapp.model.Doctor;
import org.springframework.data.domain.Page;
import java.util.List;

public interface DoctorService {
    Doctor addDoctor(Doctor doctor);
    List<Doctor> getAllDoctors();
    Doctor getDoctorById(Long id);
    Doctor updateDoctor(Long id, Doctor doctor);
    boolean deleteDoctor(Long id);
    // Method for Day 9 tests
    Page<Doctor> getDoctorsByPage(int pageNo, int pageSize);
}

