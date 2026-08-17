package com.ysf.notifications;

import java.util.Map;

public class Notification {
    private String id ;
    private String recipient ; //destinataire
    private String title ;
    private String body  ;
    private PriorityNotification priority ;
    private Map<String,String> metadata ;


    public Notification(String id, String recipient, String title, String body, PriorityNotification priority) {
        this.id = id;
        this.recipient = recipient;
        this.title = title;
        this.body = body;
        this.priority = priority;

    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Map<String, String> getMetadata() {
        return metadata;
    }

    public void setMetadata(Map<String, String> metadata) {
        this.metadata = metadata;
    }

    public PriorityNotification getPriority() {
        return priority;
    }

    public void setPriority(PriorityNotification priority) {
        this.priority = priority;
    }

    public String getBody() {
        return body;
    }

    public void setBody(String body) {
        this.body = body;
    }

    public String getRecipient() {
        return recipient;
    }

    public void setRecipient(String recipient) {
        this.recipient = recipient;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }
}
