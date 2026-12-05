package org.example.controller;

import org.example.service.JobService;
import org.example.modle.*;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/jobs")
public class JobController {

    private  final JobService jobService;

    public JobController(JobService jobService) {
        this.jobService = jobService;
    }

    @PostMapping
    public ResponseEntity<Job> submitJob(@RequestBody JobRequest request){
        Job job = jobService.submitJob(request);
        return  ResponseEntity.ok(job);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Job> getJob( @PathVariable String id){
        return  ResponseEntity.ok(
                jobService.getJob(id)
        );
    }


}
