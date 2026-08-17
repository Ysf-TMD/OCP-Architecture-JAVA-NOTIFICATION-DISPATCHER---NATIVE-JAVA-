package com.ysf;

import com.ysf.canals.*;
import com.ysf.notifications.Notification;
import com.ysf.notifications.NotificationService;
import com.ysf.notifications.PriorityNotification;

import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {


    public static void main(String[] args) {
        List<NotificationCanal> channels = List.of(
                new EmailChannel(),
                new SMSChannel(),
                new PushChannel()

        );

        NotificationService srv  = new NotificationService(channels);
        srv.addChannel(new WatsAppChannel());


        Notification urgent = new Notification("N001", "+33612345678", " Alerte", "Serveur down !", PriorityNotification.URGTENT);
        Notification high = new Notification("N002", "client@email.com", "📊 Rapport", "Rapport prêt", PriorityNotification.HIGH);

        System.out.println(srv.send(urgent));
        System.out.println(srv.send(high));
    }

}