package com.lpu.servicelayer;

import java.util.ArrayList;
import java.util.List;

import com.lpu.dao.StudentDao;
import com.lpu.entity.Course;
import com.lpu.entity.Student;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

public class StudentService {
	private StudentDao dao=new StudentDao();
	public Student registerStudent(String name,int age, double marks) {
		if(age<18 || age>100) {
			throw new IllegalArgumentException("Student must be b/w 18 to 100");
		}
		if(marks<0 || marks>100) {
			throw new IllegalArgumentException("Marks details are invalid(Should be in the range of 0 to 100.  RETRY.....)");
		}
		Student student=new Student(name,age,marks);
		return dao.saveStudent(student);
	}
	public Student getStudent(int id) {
		Student student=dao.findStudentById(id);
		if(student==null) {
			throw new IllegalArgumentException("Student by given id is not yet registered");
		}
		return student;
	}
	public void updateMarks(int id,double newMarks) {
		Student student=dao.findStudentById(id);
		if(student==null) {
			throw new IllegalArgumentException("Student by given id is not yet registered");
		}
		if(newMarks<0 || newMarks>100) {
			throw new IllegalArgumentException("Marks details are invalid(Should be in the range of 0 to 100.  RETRY.....)");
		}
		student.setMarks(newMarks);
	}
	
	public void deleteStudent(int id) {
		dao.deleteById(id);
	}
	public void assignCourse(int id,int cId) {
		dao.assignCourseToStudent(id, cId);
	}
}