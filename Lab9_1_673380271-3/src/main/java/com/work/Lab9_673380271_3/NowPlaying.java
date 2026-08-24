package com.work.Lab9_673380271_3;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class NowPlaying {
	
	private MovieService service;
	
	public NowPlaying(MovieService service){
		this.service = service;
	}
	
	public List<Movie> getMovieFromCinemaNTime(String cinema, Date time){
		return service.pullMovie(cinema, time);
	}
	
	public List<Movie> SearchAndFilterMovie(String cinema, Date time, String filterType){
		List<Movie> data = getMovieFromCinemaNTime(cinema, time);
		List<Movie> returndata = new ArrayList<Movie>();
		
		for (Movie each : data) {
			if (each.getType().contains(filterType)) {
				returndata.add(each);
			}
		}
		
		return returndata;
		
	}
	
}
