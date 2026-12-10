package com.areeb.bank.notification.dto;

import com.areeb.bank.enums.NotificationType;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.Map;

@Getter
@Setter
public class NotificationDto {

    private Long id;
    private String subject;

    @NotBlank(message = "Recipient is required")
    private String recipient;

    private String body;
    private NotificationType type;
    private LocalDateTime createdAt;
    private String templateName;
    private Map<String, Object> templateVariables;
}
