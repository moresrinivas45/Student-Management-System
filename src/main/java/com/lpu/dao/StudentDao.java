package com.lpu.dao;

import java.util.ArrayList;
import java.util.List;

import com.lpu.entity.Course;
import com.lpu.entity.Student;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class StudentDao {
	
	private EntityManagerFactory emf=Persistence.createEntityManagerFactory("dev");
	
	
	public Student saveStudent(Student s) {
		EntityManager em=emf.createEntityManager();
		EntityTransaction tx=em.getTransaction();
		tx.begin();
		em.persist(s);
		tx.commit();
		em.close();
		return s;
	}
	
	
	public Student findStudentById(int id) {
		EntityManager em=emf.createEntityManager();
		EntityTransaction tx=em.getTransaction();
		Student student=em.find(Student.class, id);
		em.close();
		return student;
	}
	
	
	public void updateStudentMarks(int id,double newMarks) {
		EntityManager em=emf.createEntityManager();
		EntityTransaction tx=em.getTransaction();
		Student student=em.find(Student.class, id);
		tx.begin();
		if(student!=null) { 
		student.setMarks(newMarks);
		em.merge(student);
		}
		tx.commit();
		em.close();
	}
	
	public void deleteById(int id) {
		EntityManager em=emf.createEntityManager();
		EntityTransaction tx=em.getTransaction();
		Student student=em.find(Student.class, id);
		tx.begin();
		if(student!=null) em.remove(student);
		tx.commit();
		em.close();
		
	}
	public void assignCourseToStudent(int studentId, int courseId) {
	    EntityManager em = emf.createEntityManager();
	    EntityTransaction et = em.getTransaction();

	    et.begin();

	    Student student = em.find(Student.class, studentId);
	    Course course = em.find(Course.class, courseId);

	    if (student != null && course != null) {

	        List<Course> courses = student.getCourse();

	        if (courses == null) {
	            courses = new ArrayList<>();
	        }

	        courses.add(course);
	        student.setCourse(courses);

	        em.merge(student);
	    }

	    et.commit();
	    em.close();
	}
}


