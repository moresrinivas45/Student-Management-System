package com.lpu.controllerlayer;

import com.lpu.entity.Course;
import com.lpu.entity.Student;
import com.lpu.servicelayer.CourseServiceLayer;
import com.lpu.servicelayer.StudentService;

public class StudentController {
	private static StudentService sc=new StudentService();
	private static CourseServiceLayer cc=new CourseServiceLayer();
	public static void main(String[] args) {
		
		Student s1=sc.registerStudent("More", 22, 33);
		Student s2=sc.registerStudent("sere", 21, 23);
		Course c1=cc.registerCourse("Java", "RAvi");
		Course c2=cc.registerCourse("Hibernate", "Sandeep");
		sc.assignCourse(s1.getId(), c1.getId());
		sc.assignCourse(s1.getId(), c2.getId());
		sc.updateMarks(1, 88);
		

		
	}

}


