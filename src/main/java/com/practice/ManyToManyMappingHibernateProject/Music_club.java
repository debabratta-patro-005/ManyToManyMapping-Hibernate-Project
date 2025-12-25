package com.practice.ManyToManyMappingHibernateProject;

import java.util.List;
import java.util.Objects;

public class Music_club {
	
	private int music_club_id;
	private String music_club_name;
	private String music_club_location;
	
	List<Student> students;
	
	public Music_club() {
		// TODO Auto-generated constructor stub
	}

	public Music_club(int music_club_id, String music_club_name, String music_club_location, List<Student> students) {
		super();
		this.music_club_id = music_club_id;
		this.music_club_name = music_club_name;
		this.music_club_location = music_club_location;
		this.students = students;
	}

	public Music_club(String music_club_name, String music_club_location, List<Student> students) {
		super();
		this.music_club_name = music_club_name;
		this.music_club_location = music_club_location;
		this.students = students;
	}

	public Music_club(String music_club_name, String music_club_location) {
		super();
		this.music_club_name = music_club_name;
		this.music_club_location = music_club_location;
	}

	public int getMusic_club_id() {
		return music_club_id;
	}

	public void setMusic_club_id(int music_club_id) {
		this.music_club_id = music_club_id;
	}

	public String getMusic_club_name() {
		return music_club_name;
	}

	public void setMusic_club_name(String music_club_name) {
		this.music_club_name = music_club_name;
	}

	public String getMusic_club_location() {
		return music_club_location;
	}

	public void setMusic_club_location(String music_club_location) {
		this.music_club_location = music_club_location;
	}

	public List<Student> getStudents() {
		return students;
	}

	public void setStudents(List<Student> students) {
		this.students = students;
	}

	@Override
	public String toString() {
		return "Music_club [music_club_id=" + music_club_id + ", music_club_name=" + music_club_name
				+ ", music_club_location=" + music_club_location + ", students=" + students + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(music_club_id, music_club_location, music_club_name, students);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Music_club other = (Music_club) obj;
		return music_club_id == other.music_club_id && Objects.equals(music_club_location, other.music_club_location)
				&& Objects.equals(music_club_name, other.music_club_name) && Objects.equals(students, other.students);
	}
	
	

}
