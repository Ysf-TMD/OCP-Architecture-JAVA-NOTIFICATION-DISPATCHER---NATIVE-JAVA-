package com.ysf.canals;

import java.util.HashMap;
import java.util.Map;

public class ChannelResult {
    private final boolean success;
    private final  String message; // for error || success
    private final  String channelName ;
    private final Long timestamp;
    private final  Map<String , Object > details ;


    public ChannelResult(boolean success, String message, String channelName,  Map<String , Object > details) {
        this.success = success;
        this.message = message;
        this.channelName = channelName;
        this.timestamp = System.currentTimeMillis();
        this.details = details != null ? new HashMap<>(details) : new HashMap<>();

    }
    public static ChannelResult success(String channelName , String message ){
        return new ChannelResult(true , channelName , message , null );
    }
    public static ChannelResult failure(String channelName , String message ){
        return new ChannelResult(false , channelName , message , null );
    }
    public boolean isSuccess() {
        return success ;
    }

    public String getChannelName (){
        return channelName;
    }
    public String getMessage (){
        return message;
    }

    public long getTimestamp () {
        return timestamp;
    }

    @Override
    public String toString () {
        return  "[" + channelName + "] " + (success ? "✅ SUCCÈS" : "❌ ÉCHEC") + " : " + message;
    }


}
