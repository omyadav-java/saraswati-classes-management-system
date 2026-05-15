package com.saraswaticlasses.repository;

import com.saraswaticlasses.model.Admission;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AdmissionRepository extends JpaRepository<Admission, Long> {

}