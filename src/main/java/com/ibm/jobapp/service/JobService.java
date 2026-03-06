package com.ibm.jobapp.service;

import com.ibm.jobapp.model.JobPost;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class JobService {

    List<JobPost> jobPostList = new ArrayList<>();

    public JobService() {

        jobPostList.add(new JobPost(1,"Java Developer","Develop backend APIs using Spring Boot",2,
                new ArrayList<>(List.of("Java","Spring Boot","MySQL"))));

        jobPostList.add(new JobPost(2,"Frontend Developer","Build responsive UI using React",1,
                new ArrayList<>(List.of("HTML","CSS","JavaScript","React"))));

        jobPostList.add(new JobPost(3,"Full Stack Developer","Work on both frontend and backend systems",3,
                new ArrayList<>(List.of("Java","Spring Boot","React","MongoDB"))));

        jobPostList.add(new JobPost(4,"DevOps Engineer","Manage CI/CD pipelines and cloud deployment",4,
                new ArrayList<>(List.of("Docker","Kubernetes","AWS","Jenkins"))));

        jobPostList.add(new JobPost(5,"Python Developer","Develop scalable backend services",2,
                new ArrayList<>(List.of("Python","Django","PostgreSQL"))));

        jobPostList.add(new JobPost(6,"Mobile App Developer","Build Android applications",2,
                new ArrayList<>(List.of("Java","Kotlin","Android"))));

        jobPostList.add(new JobPost(7,"Data Scientist","Analyze data and build ML models",3,
                new ArrayList<>(List.of("Python","Machine Learning","Pandas","TensorFlow"))));

        jobPostList.add(new JobPost(8,"Cloud Engineer","Design and manage cloud infrastructure",4,
                new ArrayList<>(List.of("AWS","Terraform","Docker"))));

        jobPostList.add(new JobPost(9,"Backend Developer","Develop REST APIs and microservices",2,
                new ArrayList<>(List.of("Java","Spring","Hibernate","MySQL"))));

        jobPostList.add(new JobPost(10,"Software Tester","Perform manual and automation testing",1,
                new ArrayList<>(List.of("Selenium","JUnit","TestNG"))));
    }

    public void addJob(JobPost job)
    {
        jobPostList.add(job);
    }

    public List<JobPost> getAllJobs()
    {
        return jobPostList;
    }
}

