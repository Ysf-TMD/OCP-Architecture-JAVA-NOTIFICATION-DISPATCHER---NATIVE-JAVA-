package com.ysf.canals;

import com.ysf.notifications.Notification;

public class WatsAppChannel  extends  BaseChannel{
    public WatsAppChannel() {
        super("Watsapp" , 2000);
    }
    @Override
    public String doSend(Notification notification){
        System.out.println("Whatsapp a " + notification.getRecipient() + " : "+ notification.getTitle() );
        return "Whatsapp envoyé " ;
    }


    @Override
    public boolean supports(Notification notification){
        String recipient = notification.getRecipient();
        return recipient != null && recipient.matches("^\\+?[0-9]{10,15}$");
    }

}
