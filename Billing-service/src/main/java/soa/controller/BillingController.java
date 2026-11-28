package soa.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import soa.entity.Billing;
import soa.service.BillingService;

@RestController
@RequestMapping("/api/billing")
public class BillingController {

    BillingService BS;

    public BillingController(BillingService BS) {
        this.BS = BS;
    }

    @PostMapping
    public Billing generateBill(@RequestBody Billing billing) {
        return BS.generateBill(billing);
    }

    @GetMapping
    public List<Billing> getAllBills() {
        return BS.getAllBills();
    }

    @GetMapping("/{id}")
    public Billing getBill(@PathVariable Long id) {
        return BS.getBillById(id);
    }
}