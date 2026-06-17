package com.Bala.CampusNotification.contoller;

import com.Bala.CampusNotification.model.Notifications;
import com.Bala.CampusNotification.service.NotifiationService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class NotificationController {

    NotifiationService notifiationService;

    NotificationController(NotifiationService notifiationService){
        this.notifiationService=notifiationService;
    }


    @GetMapping("/notifications")
    public Notifications getAllNotifications(@RequestParam Notifications notifications){
        return notifiationService.getNotificattion(notifications);
    }
}
