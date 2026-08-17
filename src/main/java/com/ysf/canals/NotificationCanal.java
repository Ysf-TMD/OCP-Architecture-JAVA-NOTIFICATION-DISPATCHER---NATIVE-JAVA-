package com.ysf.canals;

import com.ysf.notifications.Notification;

public interface NotificationCanal {
    String getName();
    boolean supports(Notification notification);
    // channel result
    ChannelResult send(Notification notification);
    int getDailyQuota(); // quota quotidien
    int getUsedQuota(); // quota pour aujourd'hui
}
