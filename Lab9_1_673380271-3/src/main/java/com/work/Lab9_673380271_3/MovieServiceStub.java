package com.work.Lab9_673380271_3;

import java.util.Date;
import java.util.List;
import java.util.ArrayList;

public class MovieServiceStub implements MovieService {
	
	
	

	@Override
	public List<Movie> pullMovie(String cinema, Date time) {
		List<Movie> stub = new ArrayList<Movie>();
		stub.add(new Movie("SpiderMan Homeless", "Standard Cinema", "Drama, Action"));
		stub.add(new Movie("MJ Miracle Night", "VIP Cinema", "Thriller, Musical"));
		stub.add(new Movie("Star War: Rise of AI", "Standard Cinema", "Action, Sci-fi"));
		stub.add(new Movie("Prestige", "IMax Cinema", "Drama, Mystery"));
		stub.add(new Movie("Killer Beans", "VIP Cinema", "Action, Aura Farming"));
		
		return stub;
	}

}
