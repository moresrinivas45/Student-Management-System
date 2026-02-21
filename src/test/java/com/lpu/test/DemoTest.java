package com.lpu.test;

import org.hibernate.annotations.Parameter;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import com.lpu.entity.Student;

public class DemoTest {
	@Test
	public void demo1() {
		Assertions.assertEquals("xyz", "xyz");
	}

	@Test
	public void demo2() {
		Assertions.assertNotNull(0, "Test fail message");// fails if null
	}

	@Test
	public void demo3() {
		Assertions.assertThrows(ArithmeticException.class, () -> {// fails for 9/9, pass for 7/0
			int res = 7 / 0;
		});

	}

	@Test
	public void demo4() {
		// checks if it is not getting exception
		Assertions.assertDoesNotThrow(() -> {// fails for 9/0, passes for 9/9 etc
			int res = 9 / 9;
		});
	}

	@Test
	public void demo5() {
		Student s1 = new Student();
		Student s2 = new Student();
		Assertions.assertSame(s1, s1);// checks if references are same(pass), fails if not same

	}

	@Test
	public void demo6() {
		int age = 19;
		if (age < 18) {
			Assertions.fail("Age is less than 18");
		}

	}

	@Test
	public void demo7() {
		int[] arr1 = { 10, 20, 6 };
		int[] arr2 = { 10, 20, 6 };
		Assertions.assertArrayEquals(arr1, arr2);
	}

	@Test
	public void demo8() {
		boolean res=true;
		Assertions.assertTrue(res);
	}

	@Test
	public void demo9() {
		boolean res = false;
		Assertions.assertFalse(res);
	}

	@ParameterizedTest
	@CsvSource({"2,3,5", "10,20,30","-1,1,0"})
	public void testAddition(int a, int b, int expected) {
		int res=a+b;
		Assertions.assertEquals(expected, res);
	}
	@BeforeAll
	public static void m1() {
		System.out.println("Executes before executing all testcases");
	}
	@AfterAll
	public static void m2() {
		System.out.println("Executes after all test cases");
	}
	@BeforeEach
	public void m3() {
		System.out.println("Executes before  each testcase");
	}
	@AfterEach
	public void m4() {
		System.out.println("Executes after each testCasse");
	}
}
