package com.goodrich.manytomanyassociation;

public class ManyToManyAssociationDemo {

	public static void main(String[] args) {
		
		Course c1 =new Course();
		       c1.setCourseId("C-111");
		       c1.setCourseName("Angular");
		       c1.setCourseCost("5000");
		       
		Course c2=new Course();
		       c2.setCourseId("C-222");
		       c2.setCourseName("JavaFullStack");
		       c2.setCourseCost("10000");
		       
		Course c3 =new Course();
		       c3.setCourseId("C-333");
		       c3.setCourseName("MYSQL");
		       c3.setCourseCost("3000");
		 
		 Course course[] = {c1,c2,c3};
		 
		 Student std1 =new Student();
		        std1.setStudId("S-111");
		        std1.setStudName("Yeshwanth");
		        std1.setStudAddr("HYD");
		        std1.setCourses(course);
		        
		 Student std2 =new Student();
		        std2.setStudId("S-222");
		        std2.setStudName("Shiva");
		        std2.setStudAddr("HYD");
		        std2.setCourses(course);
		        
		  Student std3 =new Student();
		          std3.setStudId("S-333");
		          std3.setStudName("Prem");
		          std3.setStudAddr("HYD");
		          std3.setCourses(course);
		          
		          std1.getStudentDetails();
		          std2.getStudentDetails();
		          std3.getStudentDetails();
	}

}
