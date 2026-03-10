package com.pixelshipSolution.finance_service.Repositories;

import com.pixelshipSolution.finance_service.Entities.Invoice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InvoiceRepository extends JpaRepository<Invoice, Long> {
}