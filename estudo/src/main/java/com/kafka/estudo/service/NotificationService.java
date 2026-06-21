package com.kafka.estudo.service;


import com.kafka.estudo.dto.NotificationEvent;
import com.kafka.estudo.enums.NotificationStatus;
import com.kafka.estudo.enums.NotificationType;
import com.kafka.estudo.model.Notification;
import com.kafka.estudo.repository.NotificationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSenderImpl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class NotificationService {

    private final NotificationRepository notificationRepository;
    private final JavaMailSenderImpl mailSender;

    @Transactional
    public Notification registerEvent(NotificationEvent event) {

        Notification notification = Notification.builder()
                .userId(event.userId())
                .type(NotificationType.STANDARD)
                .title(event.title())
                .message(event.message())
                .status(NotificationStatus.PENDING)
                .read(false)
                .build();

        return notificationRepository.save(notification);
    }

    public void send(Notification notification, String email) {
        try{
            SimpleMailMessage mailMessage = new SimpleMailMessage();
            mailMessage.setTo(email);
            mailMessage.setSubject(notification.getTitle());
            mailMessage.setText(notification.getMessage());

            mailSender.send(mailMessage);

            notification.setStatus(NotificationStatus.SENT);
        }catch(Exception e){
            notification.setStatus(NotificationStatus.FAILED);
        }

        notificationRepository.save(notification);

    }

}
