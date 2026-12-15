package com.example.demo.mailAlert;

import com.example.demo.entity.Product;
import com.example.demo.repository.ProductRepository;
import org.quartz.Job;
import org.quartz.JobExecutionContext;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.MailException;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;

import java.util.List;


public class StockCheckMail implements Job {

        private final ProductRepository productRepository;
        private final JavaMailSender mailSender;
        private final String adminEmail;

        public StockCheckMail(ProductRepository productRepository,
                             JavaMailSender mailSender,
                             @Value("${app.admin-email}") String adminEmail) {
            this.productRepository = productRepository;
            this.mailSender = mailSender;
            this.adminEmail = adminEmail;
        }

    @Override
    public void execute(JobExecutionContext context) {

        List<Product> products = productRepository.findByQuantity(0);

        for (Product product : products) {
            sendOutOfStockEmail(product);
        }
    }
        private void sendOutOfStockEmail(Product product) {
            try {
                SimpleMailMessage message = new SimpleMailMessage();
                message.setTo(adminEmail);
                message.setSubject("Out of Stock this product restock its immediately  - " + product.getName());
                message.setText("This is our Product: " + product.getName() + "\nID: " + product.getId() + "\n out of stock and Please restock its product immediately");
                mailSender.send(message);


                productRepository.save(product);
            } catch (MailException e) {
                System.err.println("Mail failed for this " + product.getName() + ": " + e.getMessage());
                e.printStackTrace();
            }
        }
    }

