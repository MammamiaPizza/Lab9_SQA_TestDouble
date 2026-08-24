package com.work.Lab9_673380271_3;

import java.util.Date;
import java.util.List;

public class TestInMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		NowPlaying testObj = new NowPlaying(new MovieServiceStub());
		
		List<Movie> testdata = testObj.SearchAndFilterMovie("Central KKu", new Date(), "VIP");
		
		
		
		System.out.println("VipCinema");
		
		for (Movie each: testdata) {
			System.out.println(each.getName());
			System.out.println(each.getType());
			System.out.println();
		}
		
		
		
		/// ข้อมูลใน Stub แสดงแค่ชื่อหนัง กับ Type
		/// SpiderMan Homeless,  Standard Cinema
		/// MJ Miracle Night , VIP Cinema
		/// Star War: Rise of AI,  Standard Cinema
		/// Prestige , IMax Cinema
		/// Killer Beans ,VIP Cinema
		/// 
		/// ผลลัพธ์ที่ได้ ควรจะได้ MJ Miracle Night กับ Killer Beans
	}

}
