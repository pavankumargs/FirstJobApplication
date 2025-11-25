package com.job.app.job.impl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

import org.springframework.stereotype.Service;

import com.job.app.job.Job;
import com.job.app.job.JobService;

@Service
public class JobServiceImpl implements JobService{
	
	private List<Job> jobs = new ArrayList<>();
	
	private Long nextId = 1L;

	@Override
	public List<Job> findAll() {
		return jobs;
	}

	@Override
	public void createJob(Job job) {
		job.setId(nextId++);
		jobs.add(job);
	}

	@Override
	public Job findJobById(Long id) {
		for(Job job : jobs) {
			if(job.getId().equals(id)) {
				return job;
			}
		}
		return null;
	}

	@Override
	public boolean deleteJobById(Long id) {
		ListIterator<Job> listIterator = jobs.listIterator();
		while(listIterator.hasNext()) {
			Job job = listIterator.next();
			if(job.getId().equals(id)) {
				listIterator.remove();
				return true;
			}
		}
		return false;
	}

	@Override
	public boolean updateJob(Long id, Job updatedJob) {
		for(Job job : jobs) {
			if(job.getId().equals(id)) {
				job.setTitle(updatedJob.getTitle());
				job.setDescription(updatedJob.getDescription());
				job.setMaxSalary(updatedJob.getMaxSalary());
				job.setMinSalary(updatedJob.getMinSalary());
				job.setLocation(updatedJob.getLocation());
				return true;
			}
		}
		return false;
	}

}
