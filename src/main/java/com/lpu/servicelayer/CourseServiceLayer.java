package com.lpu.servicelayer;

import com.lpu.dao.CourseDao;
import com.lpu.entity.Course;

public class CourseServiceLayer {
	//delete, update,get,register
	private CourseDao dao=new CourseDao();
	
	
	public Course registerCourse(String name, String trainer) {
		Course course=new Course(name,trainer);
		return dao.saveCourse(course);
	}
	
	public Course getCourse(int id) throws IllegalAccessException  {
		
		Course course=dao.findCourseById(id);
		if(course==null) {
			throw new IllegalAccessException("No Course available by this id");
		}
		return course;
	}
	
	public void updateTrainer(int id,String newTrainer) {
		Course course=dao.findCourseById(id);
		if(course==null) {
			throw new IllegalArgumentException("No course availbale by this id");
		}
		course.setTrainer(newTrainer);
	}
	
	public void deleteCourse(int id) {
		dao.deleteCourseById(id);
	}
	
	
}
