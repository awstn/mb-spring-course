package org.austinaguilar.myfancypdfinvoices.web;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.austinaguilar.myfancypdfinvoices.context.MyFancyPdfInvoicesApplicationConfiguration;
import org.austinaguilar.myfancypdfinvoices.model.Invoice;
import org.austinaguilar.myfancypdfinvoices.services.InvoiceService;
import org.austinaguilar.myfancypdfinvoices.services.UserService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

// tag::initMethodLarge[]
public class MyFancyPdfInvoicesServlet extends HttpServlet {

    // tag::injectedFields[]
    private UserService userService;
    private ObjectMapper objectMapper;
    private InvoiceService invoiceService;
    // end::injectedFields[]

    // tag::initMethod[]
    @Override
    public void init() throws ServletException {
        AnnotationConfigApplicationContext ctx
                = new AnnotationConfigApplicationContext(MyFancyPdfInvoicesApplicationConfiguration.class);

        // tag::shutdownhook[]
        ctx.registerShutdownHook();
        // end::shutdownhook[]

        this.userService = ctx.getBean(UserService.class);
        this.objectMapper = ctx.getBean(ObjectMapper.class);
        this.invoiceService = ctx.getBean(InvoiceService.class);
    }
    // end::initMethod[]
// end::initMethodLarge[]

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        if (request.getRequestURI().equalsIgnoreCase("/invoices")) {

            String userId = request.getParameter("user_id");
            Integer amount = Integer.valueOf(request.getParameter("amount"));

            // tag::refactoredMethod1[]
            Invoice invoice = invoiceService.create(userId, amount);

            response.setContentType("application/json; charset=UTF-8");
            String json = objectMapper.writeValueAsString(invoice);
            response.getWriter().print(json);
            // end::refactoredMethod1[]
        } else {
            response.setStatus(HttpServletResponse.SC_NOT_FOUND);
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        if (request.getRequestURI().equalsIgnoreCase("/")) {
            response.setContentType("text/html; charset=UTF-8");
            response.getWriter().print(
                    """
                            <html>
                            <body>
                            <h1>Hello World</h1>
                            <p>This is my very first, embedded Tomcat, HTML Page!</p>
                            </body>
                            </html>
                    """);
        } else if (request.getRequestURI().equalsIgnoreCase("/invoices")) {
            // tag::refactoredMethod2[]
            response.setContentType("application/json; charset=UTF-8");
            List<Invoice> invoices = invoiceService.findAll();
            response.getWriter().print(objectMapper.writeValueAsString(invoices));
            // end::refactoredMethod2[]
        }
    }
}
