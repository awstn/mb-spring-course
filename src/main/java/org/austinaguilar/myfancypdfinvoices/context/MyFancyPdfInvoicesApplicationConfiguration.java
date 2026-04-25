package org.austinaguilar.myfancypdfinvoices.context;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.austinaguilar.myfancypdfinvoices.ApplicationLauncher;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

@Configuration
@ComponentScan(basePackageClasses = ApplicationLauncher.class)
@PropertySource("classpath:/application.properties")
@PropertySource(value = "classpath:/application-${spring.profiles.active}.properties",
                ignoreResourceNotFound = true)
public class MyFancyPdfInvoicesApplicationConfiguration {

    // @Bean is still required for ObjectMapper as it is a third library
    // For InvoiceService and UserService, you add the Component annotation
    @Bean
    public ObjectMapper objectMapper() {
        return new ObjectMapper();
    }

}
