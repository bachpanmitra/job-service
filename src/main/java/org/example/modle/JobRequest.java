package org.example.modle;

public class JobRequest {
    private String name;
    private  Priorty priorty;
    private  String type;

    public String getName(){
        return name;
    }

    public void setName(String name){
        this.name = name;
    }

    public Priorty getPriorty(){
        return priorty;
    }

    public void setPriorty(Priorty priorty){
        this.priorty = priorty;
    }

    public String getType(){
        return type;
    }

    public void setType(String type){
        this.type = type;
    }
}
