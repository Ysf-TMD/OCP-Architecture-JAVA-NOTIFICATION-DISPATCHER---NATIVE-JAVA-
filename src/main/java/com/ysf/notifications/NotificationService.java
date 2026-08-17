package com.ysf.notifications;

import com.ysf.canals.ChannelResult;
import com.ysf.canals.NotificationCanal;
import com.ysf.dispatcher.ChannelDispatcher;
import com.ysf.router.NotificationRouter;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

public class NotificationService {

    private final NotificationRouter router  ;
    private final ChannelDispatcher dispatcher ;
    private final List<NotificationCanal> channels ;
    private final Logger logger = Logger.getLogger(this.getClass().getName());


    public NotificationService(List<NotificationCanal> channels) {
        this.channels = new ArrayList<>(channels);
        this.router = new   NotificationRouter();
        this.dispatcher = new ChannelDispatcher() ;
    }


    public ChannelResult send(Notification notification ){
        logger.info("Envoi id  : " + notification.getId() + "( Priorité" + notification.getPriority() + ")");
        List<NotificationCanal> selectedChannels = router.route(notification ,channels );
        ChannelResult  result = dispatcher.dispatch(notification , selectedChannels) ;
        if(result.isSuccess()){
            logger.info("Evoyer via  : " + result.getChannelName());
        }else {
            logger.severe("Echec  " + result.getMessage());
        }
        return result ;

    }

    public void addChannel (NotificationCanal canal){
        channels.add(canal);
        logger.info("Canal ajouté : " + canal.getName());
    }
}
