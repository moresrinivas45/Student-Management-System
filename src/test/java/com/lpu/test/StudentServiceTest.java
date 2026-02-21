package com.lpu.test;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import com.lpu.servicelayer.StudentService;

public class StudentServiceTest {
	static StudentService s=null;
	@BeforeAll
	public static void createObject()
	{
		s=new StudentService();
	}
	@Test
	public void registerStudentTest() {
		
	}
}
