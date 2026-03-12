package com.klef.fsad.exam.repository;

import com.klef.fsad.exam.model.Invoice;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InvoiceRepository extends JpaRepository<Invoice, Integer> {
}

