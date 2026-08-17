package com.ysf.canals;

import com.ysf.notifications.Notification;

public class PushChannel  extends BaseChannel{
    public PushChannel() {
        super("Push" , 50000);
    }

    @Override
    protected String doSend(Notification notification) throws Exception {
        System.out.println("Push a  " + notification.getRecipient() + " : " + notification.getTitle());
        return "Push envoyée";
    }


}
