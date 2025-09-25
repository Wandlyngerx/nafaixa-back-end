package com.app.nafaixa.repositories;

import com.app.nafaixa.entities.Report;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface ReportRepository extends JpaRepository<Report, Long> {
    List<Report> findByUserId(UUID id);
    boolean existsByAddress_Street(String street);

}
