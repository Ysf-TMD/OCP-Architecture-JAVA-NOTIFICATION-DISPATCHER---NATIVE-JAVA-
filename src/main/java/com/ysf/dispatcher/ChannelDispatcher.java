package com.ysf.dispatcher;

import com.ysf.canals.ChannelResult;
import com.ysf.canals.NotificationCanal;
import com.ysf.notifications.Notification;

import java.util.List;
import java.util.logging.Logger;

public class ChannelDispatcher {
    private final Logger  logger = Logger.getLogger(this.getClass().getName());
    public ChannelResult dispatch (Notification notification , List<NotificationCanal> channels){
        for(NotificationCanal channel  : channels){
            if(!channel.supports(notification)){
                logger.info(channel.getName() + " ne support pas cette notification " );
                continue  ;
            }
            logger.info("Tentative avec " + channel.getName());
            ChannelResult result = channel.send(notification) ;
            logger.info(result.getMessage());
            if(result.isSuccess()){
                return result;
            }

        }
        return ChannelResult.failure("fallback" , "Tous les canaux ont échoué");


    }
}
