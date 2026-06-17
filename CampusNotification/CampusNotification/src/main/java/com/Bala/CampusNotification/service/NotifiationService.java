package com.Bala.CampusNotification.service;

import com.Bala.CampusNotification.model.Notifications;
import org.springframework.stereotype.Service;

import javax.management.Notification;
import java.util.ArrayList;
import java.util.List;

@Service
public class NotifiationService {

    List<Notifications> notificationsList = new ArrayList<>();

    public List<Notifications> getAllNotifications(){
        return notificationsList;
    }

    public Notifications getNotificattion(Notifications notificationsList){
        if(notificationsList != null){
            return notificationsList;
        }
        return notificationsList;
    }
}
