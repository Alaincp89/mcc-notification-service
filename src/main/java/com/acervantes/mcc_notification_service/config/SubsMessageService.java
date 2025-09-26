package com.acervantes.mcc_notification_service.config;

import com.acervantes.mcc_notification_service.event.CreditDisbursementEvent;
import com.acervantes.mcc_notification_service.service.NotificationService;
import com.azure.messaging.servicebus.ServiceBusErrorContext;
import com.azure.messaging.servicebus.ServiceBusReceivedMessage;
import com.azure.messaging.servicebus.ServiceBusReceivedMessageContext;
import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;
import com.fasterxml.jackson.databind.ObjectMapper;

@Log4j2
@Service
@AllArgsConstructor
public class SubsMessageService {

    private final ObjectMapper objectMapper;
    private final NotificationService notificationService;



    public void processMessage(ServiceBusReceivedMessageContext messageContext){
        ServiceBusReceivedMessage message = messageContext.getMessage();
        try {
            String payload = message.getBody().toString();
            CreditDisbursementEvent event = objectMapper.readValue(payload, CreditDisbursementEvent.class);
            log.info("Processing event: {}", event);
            this.notificationService.sendNotification(event);

        }catch (Exception e){
            log.error("Error processing event", e);
        }

    }

    public void processError(ServiceBusErrorContext context){
        log.error("Service Bus error. Namespace: {}, Entity: {}, Reason: {}",
                context.getFullyQualifiedNamespace(),
                context.getEntityPath(),
                context.getException() != null ? context.getException().getMessage() : "n/a",
                context.getException());
    }
}
