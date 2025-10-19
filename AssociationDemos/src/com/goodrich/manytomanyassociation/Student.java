package com.goodrich.manytomanyassociation;

public class Student {
	private String studId;
	private String studName;
	private String studAddr;
	
	private Course courses[];

	public String getStudId() {
		return studId;
	}

	public void setStudId(String studId) {
		this.studId = studId;
	}

	public String getStudName() {
		return studName;
	}

	public void setStudName(String studName) {
		this.studName = studName;
	}

	public String getStudAddr() {
		return studAddr;
	}

	public void setStudAddr(String studAddr) {
		this.studAddr = studAddr;
	}

	public Course[] getCourses() {
		return courses;
	}

	public void setCourses(Course[] courses) {
		this.courses = courses;
	}
	
	public void getStudentDetails()
	{
		
		System.out.println("Student Details are...!!");
		System.out.println("=========================");
		System.out.println("Student Id is:"+studId);
		System.out.println("Student Name is:"+studName);
		System.out.println("Student Addr is:"+studAddr);
		System.out.println("=========================");
		for(Course course: courses)
		{
			System.out.println("Course Id is:"+course.getCourseId()+"\t");
			System.out.println("Course Name is:"+course.getCourseName()+"\t");
			System.out.println("Course Cost is :"+course.getCourseCost()+"\t");
		}
		
	}
		

}
