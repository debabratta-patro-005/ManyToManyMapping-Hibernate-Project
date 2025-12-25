package com.practice.ManyToManyMappingHibernateProject;

import java.util.Objects;
import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table
public class Student {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int student_id;
	
	@Column
	private String student_name;
	
	@Column
	private String student_email;
	
	// Bidirectional Many to Many mapping
	private Set<Music_club> music_clubs;
	
	public Student() {
		// TODO Auto-generated constructor stub
	}
	
	

	public Student(String student_name, String student_email, Set<Music_club> music_clubs) {
		super();
		this.student_name = student_name;
		this.student_email = student_email;
		this.music_clubs = music_clubs;
	}



	public Student(int student_id, String student_name, String student_email, Set<Music_club> music_clubs) {
		super();
		this.student_id = student_id;
		this.student_name = student_name;
		this.student_email = student_email;
		this.music_clubs = music_clubs;
	}



	public Student(int student_id, String student_name, String student_email) {
		super();
		this.student_id = student_id;
		this.student_name = student_name;
		this.student_email = student_email;
	}

	public Student(String student_name, String student_email) {
		super();
		this.student_name = student_name;
		this.student_email = student_email;
	}

	public int getStudent_id() {
		return student_id;
	}

	public void setStudent_id(int student_id) {
		this.student_id = student_id;
	}

	public String getStudent_name() {
		return student_name;
	}

	public void setStudent_name(String student_name) {
		this.student_name = student_name;
	}

	public String getStudent_email() {
		return student_email;
	}

	public void setStudent_email(String student_email) {
		this.student_email = student_email;
	}



	public Set<Music_club> getMusic_clubs() {
		return music_clubs;
	}



	public void setMusic_clubs(Set<Music_club> music_clubs) {
		this.music_clubs = music_clubs;
	}



	@Override
	public String toString() {
		return "Student [student_id=" + student_id + ", student_name=" + student_name + ", student_email="
				+ student_email + ", music_clubs=" + music_clubs + "]";
	}



	@Override
	public int hashCode() {
		return Objects.hash(music_clubs, student_email, student_id, student_name);
	}



	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Student other = (Student) obj;
		return Objects.equals(music_clubs, other.music_clubs) && Objects.equals(student_email, other.student_email)
				&& student_id == other.student_id && Objects.equals(student_name, other.student_name);
	}
	
	

}
