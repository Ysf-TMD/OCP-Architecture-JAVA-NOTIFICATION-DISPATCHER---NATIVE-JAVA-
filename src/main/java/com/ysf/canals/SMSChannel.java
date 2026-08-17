package com.ysf.canals;

import com.ysf.notifications.Notification;

public class SMSChannel extends BaseChannel{
    public SMSChannel() {
        super("SMS" , 1000);
    }



    @Override
    protected String doSend(Notification notification) throws Exception {
        String body = notification.getBody();
        if(body.length() > 160 ){
            body = body.substring(0, 157) + " ... ";

        }
        System.out.println("SMS a " + notification.getRecipient() + " : " + body );

        return "SMS envoyé";
    }

    @Override
    public boolean supports(Notification notification) {
        String recipient = notification.getRecipient();
        return recipient != null &&  recipient.matches("^\\+?[0-9]{10,15}$");
    }
}
