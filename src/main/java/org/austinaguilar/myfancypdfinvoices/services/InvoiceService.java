package org.austinaguilar.myfancypdfinvoices.services;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.austinaguilar.myfancypdfinvoices.model.Invoice;
import org.austinaguilar.myfancypdfinvoices.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@Component
public class InvoiceService {

    // CopyOnWriteArrayList is thread-safe. ArrayList isn't
    private List<Invoice> invoices = new CopyOnWriteArrayList<>(); // (1)

    private final UserService userService;
    private final String cdnUrl;

    public InvoiceService(UserService userService, @Value("${cdn.url}") String cdnUrl) {
        this.userService = userService;
        this.cdnUrl = cdnUrl;
    }

    @PostConstruct // Spring instantiated InvoiceService, injected your dependencies, then called your init() function because of @PostConstruct
    public void init() {
        System.out.println("Fetching PDF Template from S3...");
        // TODO Download from s3 and save locally
    }

    @PreDestroy // this is called when you shutdown applicationContext gracefully. Clears up any open resources or close any db connections
    public void shutdown() {
        System.out.println("Deleting downloaded templates...");
    }


    public List<Invoice> findAll() {
        return invoices;
    }

    public Invoice create(String userId, Integer amount) {
        User user = userService.findById(userId);
        if (user == null) {
            throw new IllegalStateException();
        }

        // TODO real pdf creation and storing it on network server
        Invoice invoice = new Invoice(userId, amount, cdnUrl + "/images/default/sample.pdf");
        invoices.add(invoice);
        return invoice;
    }


}
