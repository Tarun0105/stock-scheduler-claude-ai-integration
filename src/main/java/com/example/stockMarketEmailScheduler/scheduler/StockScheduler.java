package com.example.stockMarketEmailScheduler.scheduler;




import com.example.stockMarketEmailScheduler.service.ClaudeService;
import com.example.stockMarketEmailScheduler.service.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class StockScheduler {

    @Autowired
    private ClaudeService claudeService;

    @Autowired
    private EmailService emailService;

    @Scheduled(cron = "${scheduler.cron}")
    public void runDailyStockJob() {
        System.out.println("Scheduler triggered at: " + java.time.LocalDateTime.now());

        String response = claudeService.getStockRecommendation();

        System.out.println("Claude response received");

        emailService.sendEmail(response);

        System.out.println("Stock email sent successfully.");
    }
}