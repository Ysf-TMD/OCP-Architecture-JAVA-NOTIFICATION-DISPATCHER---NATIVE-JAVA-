package com.ysf.router;

import com.ysf.canals.NotificationCanal;
import com.ysf.notifications.Notification;

import java.util.List;

public interface RoutingRule {
    List<String> apply(Notification notification , List<NotificationCanal> availableChannels );
}
