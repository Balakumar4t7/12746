package com.Bala.CampusNotification.model;

public class Notifications {

    private int ID;
    private String type;
    private String Message;
    private String timeStamp;

    public int getID() {
        return ID;
    }
    Notifications( int ID,String type,String Message,String timeStamp){
        this.ID=ID;
        this.type=type;
        this.Message=Message;
        this.timeStamp=timeStamp;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getMessage() {
        return Message;
    }

    public void setMessage(String message) {
        Message = message;
    }

    public String getTimeStamp() {
        return timeStamp;
    }

    public void setTimeStamp(String timeStamp) {
        this.timeStamp = timeStamp;
    }
}
