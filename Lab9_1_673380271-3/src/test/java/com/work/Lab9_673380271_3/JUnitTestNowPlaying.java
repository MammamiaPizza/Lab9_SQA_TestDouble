package com.work.Lab9_673380271_3;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class JUnitTestNowPlaying {
	
	NowPlaying testObj = new NowPlaying(new MovieServiceStub());

	@Test
	@DisplayName("Test Pull VIP Cinema")
	void test() {
		List<Movie> data = testObj.SearchAndFilterMovie("Central KKu", new Date(), "VIP");
		List<String> result = new ArrayList<String>();
		for (Movie each: data) {
			result.add(each.getName());
		}
		
		List<String> expected = Arrays.asList("MJ Miracle Night", "Killer Beans");
		
		assertEquals(expected, result);
	}
	
	@Test
	@DisplayName("Test Pull IMax")
	void test2() {
		List<Movie> data = testObj.SearchAndFilterMovie("Central KKu", new Date(), "IMax");
		List<String> result = new ArrayList<String>();
		for (Movie each: data) {
			result.add(each.getName());
		}
		
		List<String> expected = Arrays.asList("Prestige");
		
		assertEquals(expected, result);
	}

}
