package org.example.java_web_service_session07_bai1;

import org.example.java_web_service_session07_bai1.service.TransactionService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@SpringBootApplication
@EnableAspectJAutoProxy
public class JavaWebServiceSession07Bai1Application {

    public static void main(String[] args) {
        SpringApplication.run(JavaWebServiceSession07Bai1Application.class, args);
    }
    @Bean
    public CommandLineRunner runner(TransactionService service){
        return args -> {
            service.processPayment("12345", 100000.0);
        };
    }

}
