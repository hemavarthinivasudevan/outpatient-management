package com.examly.springapp.service;

import com.examly.springapp.model.MedicalRecord;
import java.util.List;

public interface MedicalRecordService {

    MedicalRecord addMedicalRecord(MedicalRecord medicalRecord);

    MedicalRecord getMedicalRecordById(Long id);

    MedicalRecord updateMedicalRecord(Long id, MedicalRecord medicalRecord);

    List<MedicalRecord> getMedicalRecordsByPatient(Long patientId);

    List<MedicalRecord> getRecordsByPatientId(Long patientId);
}

