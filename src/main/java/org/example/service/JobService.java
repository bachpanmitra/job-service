package org.example.service;

import org.example.modle.*;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class JobService {


    private final Map<String, Job> jobs = new ConcurrentHashMap<>();

    public  Job submitJob(JobRequest request){
        if(request == null || request.getName() == null ||
             request.getName().isBlank() || request.getPriorty()==null) {
            throw new RuntimeException(
                    "Job name and priority is required "
            );
        }

        Job job = new Job(
                UUID.randomUUID().toString(),
                request.getName(),
                request.getPriorty()
        );

        jobs.put(job.getId(), job);

        if (job.getPriorty() == Priorty.HIGH){
            //wroker.process(job)
        }

        return job;
    }

    public Job getJob(String id){
        Job job = jobs.get(id);
        if ( job == null){
            throw  new RuntimeException(
                    "Job not found " +id
            );
        }
        return job;
    }

}
