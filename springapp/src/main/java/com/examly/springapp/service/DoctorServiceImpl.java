// File: src/main/java/com/examly/springapp/service/DoctorServiceImpl.java
package com.examly.springapp.service;

import com.examly.springapp.model.Doctor;
import com.examly.springapp.repository.DoctorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DoctorServiceImpl implements DoctorService {
    @Autowired private DoctorRepository doctorRepository;

    @Override public Doctor addDoctor(Doctor d) { return doctorRepository.save(d); }
    @Override public List<Doctor> getAllDoctors() { return doctorRepository.findAll(); }
    @Override public Doctor getDoctorById(Long id) { return doctorRepository.findById(id).orElse(null); }
    @Override public Doctor updateDoctor(Long id, Doctor d) {
        if (doctorRepository.existsById(id)) {
            d.setId(id);
            return doctorRepository.save(d);
        }
        return null;
    }
    @Override public boolean deleteDoctor(Long id) {
        if (doctorRepository.existsById(id)) {
            doctorRepository.deleteById(id);
            return true;
        }
        return false;
    }

    @Override
    public Page<Doctor> getDoctorsByPage(int pageNo, int pageSize) {
        // Essential for Day 9 tests: returns a Page object with metadata
        return doctorRepository.findAll(PageRequest.of(pageNo, pageSize));
    }
}

