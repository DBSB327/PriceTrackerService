package com.example.pricetrackerservice.repository;

import com.example.pricetrackerservice.enums.Status;
import com.example.pricetrackerservice.model.Alert;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AlertRepository extends JpaRepository<Alert,Long> {
    List<Alert> findByStatus(Status status);
    Page<Alert> findByUserId(Long userId, Pageable pageable);

    Page<Alert> findByUserIdAndStatus(Long userId, Status status, Pageable pageable);
}
