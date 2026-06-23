package com.vehicleservicemanagementsystem.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.vehicleservicemanagementsystem.entity.Invoice;
import com.vehicleservicemanagementsystem.repository.InvoiceRepository;

@Service
public class InvoiceServiceImpl implements InvoiceService {

    private final InvoiceRepository invoiceRepository;

    public InvoiceServiceImpl(InvoiceRepository invoiceRepository) {
        this.invoiceRepository = invoiceRepository;
    }

    @Override
    public Invoice saveInvoice(Invoice invoice) {
        return invoiceRepository.save(invoice);
    }

    @Override
    public List<Invoice> getAllInvoices() {
        return invoiceRepository.findAll();
    }

    @Override
    public Invoice getInvoiceById(Long id) {
        return invoiceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Invoice Not Found"));
    }

    @Override
    public Invoice updateInvoice(Long id, Invoice invoice) {

        Invoice existing = getInvoiceById(id);

        existing.setAmount(invoice.getAmount());
        existing.setInvoiceDate(invoice.getInvoiceDate());
        existing.setPaymentStatus(invoice.getPaymentStatus());

        return invoiceRepository.save(existing);
    }

    @Override
    public void deleteInvoice(Long id) {
        invoiceRepository.deleteById(id);
    }
}