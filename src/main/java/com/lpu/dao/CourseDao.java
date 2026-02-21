package com.lpu.dao;

import com.lpu.entity.Course;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class CourseDao {
	private EntityManagerFactory emf=Persistence.createEntityManagerFactory("dev");
	
	public Course saveCourse(Course c) {
		EntityManager em=emf.createEntityManager();
		EntityTransaction tx=em.getTransaction();
		tx.begin();
		em.persist(c);
		tx.commit();
		em.close();
		return c;
	}
	
	public void updateCourseTrainer(int id) {
		EntityManager em=emf.createEntityManager();
		EntityTransaction tx=em.getTransaction();
		Course course=em.find(Course.class, id);
		tx.begin();
		if(course!=null) {
			course.setTrainer("Ravi Kumar");
			tx.begin();
			em.merge(course);
		}
			tx.commit();
			em.close();
		}
	public Course findCourseById(int id) {
		EntityManager em=emf.createEntityManager();
//		EntityTransaction tx=em.getTransaction();
		Course c=em.find(Course.class, id);
		em.close();
		return c;
	}
	public void deleteCourseById(int id) {
		EntityManager em=emf.createEntityManager();
		EntityTransaction tx=em.getTransaction();
		tx.begin();
		Course c=em.find(Course.class, id);
		if(c!=null) {
			em.remove(c);
			tx.commit();
		}
		em.close();
	}
	
}
