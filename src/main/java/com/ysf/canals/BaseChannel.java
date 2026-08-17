package com.ysf.canals;

import com.ysf.notifications.Notification;

import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;

public abstract  class BaseChannel implements NotificationCanal{
    protected final String name  ;
    private final int dailyQuota ;
    private final AtomicInteger usedQuota = new AtomicInteger(0) ;
    private final Random random = new Random();






    public BaseChannel(String name , int dailyQuota ) {
        this.name = name ;
        this.dailyQuota = dailyQuota ;
    }

    @Override
    public String getName(){
        return name ;
    }

    @Override
    public boolean supports(Notification notification) {
        return true ; // touts les canneaux supportent tous
    }

    @Override
    public ChannelResult send(Notification notification) {
        if(usedQuota.get() > dailyQuota){
            return ChannelResult.failure(name , "Quota journalier attieint ("+dailyQuota+")");
        }

        if(usedQuota.doubleValue()< 0.1){
            return ChannelResult.failure(name,"Erreur technique simulé");
        }

       try{
           // test d'envoi reel ( delegué a la sous classe )
           String result = doSend(notification);
           usedQuota.incrementAndGet();
           return ChannelResult.success(name , result);
       }catch (Exception e){
           return ChannelResult.failure(name,e.getMessage());
       }

    }
    public void resetQuota(){
        usedQuota.set(0);
    }
    protected abstract String doSend(Notification notification) throws  Exception;

    @Override
    public int getDailyQuota() {
        return dailyQuota ;
    }

    @Override
    public int getUsedQuota() {
        return usedQuota.get() ;
    }


}
