package com.ysf.router;

import com.ysf.canals.NotificationCanal;
import com.ysf.notifications.Notification;
import com.ysf.notifications.PriorityNotification;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class NotificationRouter {
    private final List<RoutingRule> rules = new ArrayList<>();
    public NotificationRouter(){
        addRule((notification , channels )->{
            if ( notification.getPriority() == PriorityNotification.URGTENT){
                return List.of("SMS" , "Push" , "Email"  );
            }
            return null ;
        });


        addRule((notification , channels )->{
            if ( notification.getPriority() == PriorityNotification.HIGH){
                return List.of("SMS" , "Push" , "Email"  );
            }
            return null ;
        });

        addRule((notification , channels) ->{
            if ( notification.getPriority() == PriorityNotification.NORMAL){
                return List.of( "Push" , "Email"  );
            }
            return null ;
        });


        addRule((notification , channels )->{
            if ( notification.getPriority() == PriorityNotification.LOW){
                return List.of( "Email"  );
            }
            return null  ;
        });
    }

    public List<NotificationCanal> route(Notification notification , List<NotificationCanal> channels){
        for( RoutingRule rule : rules ){
            List<String >channelNames = rule.apply(notification , channels ) ;
            if(channelNames != null ){
                return channels.stream()
                        .filter(ch -> channelNames.contains(ch.getName()))
                        .collect(Collectors.toList()) ;

            }
        }
        return new ArrayList<>(channels) ;
    }




    public void addRule(RoutingRule rule ){
        rules.add(rule);
    }
}
