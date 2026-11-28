package soa.service;

import java.util.List;

import org.springframework.stereotype.Service;

import soa.entity.Notification;
import soa.repository.NotificationRepository;

@Service
public class NotificationService {

    private final NotificationRepository notificationRepository;

    public NotificationService(NotificationRepository notificationRepository) {
        this.notificationRepository = notificationRepository;
    }

    // Create notification
    public Notification createNotification(Notification notification) {
        return notificationRepository.save(notification);
    }

    // Get all notifications
    public List<Notification> getAllNotifications() {
        return notificationRepository.findAll();
    }

    // Get notifications by user ID
    public List<Notification> getNotificationsByUserId(Long userId) {
        return notificationRepository.findByUserIdOrderByCreatedAtDesc(userId);
    }

    // Get notification by ID
    public Notification getNotificationById(Long id) {
        return notificationRepository.findById(id).orElse(null);
    }

    // Mark notification as read
    public Notification markAsRead(Long id) {
        Notification notification = getNotificationById(id);

        if (notification != null) {
            notification.setReadStatus(true);
            return notificationRepository.save(notification);
        }

        return null;
    }
}