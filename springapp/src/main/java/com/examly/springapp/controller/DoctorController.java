// File: src/main/java/com/examly/springapp/controller/DoctorController.java
package com.examly.springapp.controller;

import com.examly.springapp.model.Doctor;
import com.examly.springapp.service.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/doctors")
public class DoctorController {
    @Autowired private DoctorService doctorService;

    @PostMapping
    public ResponseEntity<Doctor> addDoctor(@RequestBody Doctor doctor) {
        return new ResponseEntity<>(doctorService.addDoctor(doctor), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Doctor>> getAllDoctors() {
        List<Doctor> list = doctorService.getAllDoctors();
        if (list.isEmpty()) return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        return new ResponseEntity<>(list, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Doctor> getDoctorById(@PathVariable Long id) {
        Doctor d = doctorService.getDoctorById(id);
        return d != null ? ResponseEntity.ok(d) : ResponseEntity.notFound().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Doctor> updateDoctor(@PathVariable Long id, @RequestBody Doctor doctor) {
        Doctor updated = doctorService.updateDoctor(id, doctor);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Boolean> deleteDoctor(@PathVariable Long id) {
        return ResponseEntity.ok(doctorService.deleteDoctor(id));
    }

    // MANDATORY FOR DAY 9 - satisfies path /doctors/page/{pageNo}/{pageSize}
    @GetMapping("/page/{pageNo}/{pageSize}")
    public ResponseEntity<Page<Doctor>> getDoctorsByPage(
            @PathVariable int pageNo, 
            @PathVariable int pageSize) {
        // Returning a Page object ensures JSON includes $.content and $.pageable metadata
        return ResponseEntity.ok(doctorService.getDoctorsByPage(pageNo, pageSize));
    }
}

