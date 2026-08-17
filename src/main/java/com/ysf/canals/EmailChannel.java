package com.ysf.canals;

import com.ysf.notifications.Notification;

public class EmailChannel extends BaseChannel {


    public EmailChannel() {
        super("Email" , 100000);
    }
    @Override
    protected String doSend(Notification notification) throws Exception {


        String formatted = "Email a " + notification.getRecipient() + "\n"
                + "Sujet : " +  notification.getTitle() + "\n"
                + "corps : " + notification.getBody();
        System.out.println(formatted);
        return "Email envoyée avec success ";
    }
}
