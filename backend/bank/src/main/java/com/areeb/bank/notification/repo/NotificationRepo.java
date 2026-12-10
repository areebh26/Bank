package com.areeb.bank.notification.repo;

import com.areeb.bank.notification.entity.Notification;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NotificationRepo extends JpaRepository<Notification, Long> {

    List<Notification> findByUserId(Long userId);
}
