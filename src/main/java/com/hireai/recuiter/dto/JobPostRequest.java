package com.hireai.recuiter.dto;

public class JobPostRequest {
    
	private String title;
    private String location;
    private String experience;
    private String shortNote;
    
   
	public JobPostRequest() {
		super();
	}
	public JobPostRequest(String title, String location, String experience, String shortNote) {
		super();
		this.title = title;
		this.location = location;
		this.experience = experience;
		this.shortNote = shortNote;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public String getExperience() {
		return experience;
	}
	public void setExperience(String experience) {
		this.experience = experience;
	}
	public String getShortNote() {
		return shortNote;
	}
	public void setShortNote(String shortNote) {
		this.shortNote = shortNote;
	}
	@Override
	public String toString() {
		return "JobPostRequest [title=" + title + ", location=" + location + ", experience=" + experience
				+ ", shortNote=" + shortNote + "]";
	}
    
    
    
}
