package com.microservice.email.consumers;

import com.microservice.email.dtos.EmailRecordDTO;
import com.microservice.email.models.EmailModel;
import com.microservice.email.services.EmailService;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.BeanUtils;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

@Component
public class EmailConsumer {

    final EmailService emailService;

    public EmailConsumer(EmailService emailService) {
        this.emailService = emailService;
    }

    @RabbitListener(queues = "${broker.queue.email.name}")
    public void listenEmailQueue(@Payload EmailRecordDTO emailRecord)
    {
        var email = new EmailModel();
        BeanUtils.copyProperties(emailRecord, email);

        var teste = emailService.sendEmail(email);
    }
}
