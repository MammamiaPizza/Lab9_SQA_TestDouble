package com.work.Lab9_673380271_3;

import java.util.Date;
import java.util.List;

public interface MovieService {
	
	public List<Movie> pullMovie(String cinema, Date time);
}
