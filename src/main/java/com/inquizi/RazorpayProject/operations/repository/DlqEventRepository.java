package com.inquizi.RazorpayProject.operations.repository;

import com.inquizi.RazorpayProject.operations.entity.DlqEvent;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface DlqEventRepository extends JpaRepository<DlqEvent, UUID> {
}
