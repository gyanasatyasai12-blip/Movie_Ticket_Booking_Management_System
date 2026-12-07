package com.mtbs;
public class Movie {
	private String movieid;
	private String moviename;
	private String language;
	private String genre;
	public Movie(String movieid, String moviename, String language, String genre) {
		super();
		this.movieid = movieid;
		this.moviename = moviename;
		this.language = language;
		this.genre = genre;
	}
	public String getMovieid() {
		return movieid;
	}
	public void setMovieid(String movieid) {
		this.movieid = movieid;
	}
	public String getMoviename() {
		return moviename;
	}
	public void setMoviename(String moviename) {
		this.moviename = moviename;
	}
	public String getLanguage() {
		return language;
	}
	public void setLanguage(String language) {
		this.language = language;
	}
	public String getGenre() {
		return genre;
	}
	public void setGenre(String genre) {
		this.genre = genre;
	}
	@Override
	public String toString() {
		return "Movie [movieid=" + movieid + ", moviename=" + moviename + ", language=" + language + ", genre=" + genre
				+ "]";
	}
	

}
