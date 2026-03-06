package com.ibm.jobapp.controller;

import com.ibm.jobapp.model.JobPost;
import com.ibm.jobapp.service.JobService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;


@Controller
public class JobController {

    private final JobService jobService;

    public JobController(JobService jobService) {
        this.jobService = jobService;
    }

    @GetMapping({"/","/home"})
    public String home()
    {
        return "home";
    }

    @GetMapping("/addjob")
    public String addJob()
    {
        return "addjob";
    }

    @PostMapping("/handleForm")
    public String handleForm(JobPost jobPost)
    {
        jobService.addJob(jobPost);
        return "success";
    }

    @GetMapping("/viewalljobs")
    public String getAllJobs(Model model)
    {
        List<JobPost> jobs = jobService.getAllJobs();
        model.addAttribute("jobPosts",jobs);
        return "viewalljobs";


    }
}
