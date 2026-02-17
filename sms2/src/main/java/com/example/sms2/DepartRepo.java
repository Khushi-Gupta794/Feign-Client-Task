package com.example.sms2;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DepartRepo extends JpaRepository<DepartmentEntity, Long> {
}
