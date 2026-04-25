package org.austinaguilar.myfancypdfinvoices.services;

import jakarta.annotation.PostConstruct;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Service // same as @Component, just more specific
@Profile("dev") // this bean will only exist when started up in a dev environment
public class DummyInvoiceServiceLoader {

    private final InvoiceService invoiceService;

    public DummyInvoiceServiceLoader(InvoiceService invoiceService) {
        this.invoiceService = invoiceService;
    }

    @PostConstruct
    public void setup() {
        System.out.println("Creating dev invoices");
        invoiceService.create("somUserId", 50);
        invoiceService.create("someOtherUserId", 100);
    }
}
