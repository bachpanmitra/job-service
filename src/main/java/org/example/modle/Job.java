package org.example.modle;


public class Job {

    private String id;
    private String name;
    private Priorty priorty;
    private JobStatus status;


    public  Job ( String id, String name, Priorty p){
        this.id = id;
        this.name = name;
        this.priorty = p;
        this.status = JobStatus.PENDING;
    }


    public  String getId(){
        return id;
    }

    public  String getName(){
        return name;
    }

    public JobStatus getStatus(){
        return  status;
    }


    public  Priorty getPriorty(){
        return  priorty;
    }


}
