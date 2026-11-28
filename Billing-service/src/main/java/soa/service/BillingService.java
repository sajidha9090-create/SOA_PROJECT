package soa.service;

import java.util.List;

import org.springframework.stereotype.Service;

import soa.entity.Billing;
import soa.repository.BillingRepository;

@Service
public class BillingService {

    BillingRepository BR;

    public BillingService(BillingRepository BR) {
        this.BR = BR;
    }

    public Billing generateBill(Billing billing) {

        double total = billing.getEnergyConsumed()
                * billing.getRatePerUnit();

        billing.setTotalAmount(total);
        billing.setStatus("GENERATED");

        return BR.save(billing);
    }

    public List<Billing> getAllBills() {
        return BR.findAll();
    }

    public Billing getBillById(Long id) {
        return BR.findById(id).orElse(null);
    }
}