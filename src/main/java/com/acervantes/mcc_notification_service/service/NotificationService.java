package com.acervantes.mcc_notification_service.service;

import com.acervantes.mcc_notification_service.event.CreditDisbursementEvent;
import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.mail.javamail.MimeMessagePreparator;
import org.springframework.stereotype.Service;

@Log4j2
@Service
@AllArgsConstructor
public class NotificationService {

    private JavaMailSender mailSender;

    public void sendNotification(CreditDisbursementEvent creditDisbursementEvent){
        MimeMessagePreparator messagePreparator = mimeMessage -> {
            MimeMessageHelper messageHelper = new MimeMessageHelper(mimeMessage);
            messageHelper.setFrom("alaincervantesp@gmail.com");
            messageHelper.setTo(creditDisbursementEvent.getEmail());
            messageHelper.setSubject("Notification Service");
            messageHelper.setText("Dear Customer, your credit disbursement of S/ " + creditDisbursementEvent.getAmount()
                    + " has been successfully completed.");
        };
        try {
            mailSender.send(messagePreparator);
        }catch (Exception e){
            log.error("Error sending notification", e);
            throw new RuntimeException();
        }
        log.info("sendNotification creditDisbursementEvent");
    }
}
