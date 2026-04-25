package com.example.demo.repository;

import com.example.demo.entity.LeadAccessLog;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface LeadAccessLogRepository extends JpaRepository<LeadAccessLog, UUID> {}
