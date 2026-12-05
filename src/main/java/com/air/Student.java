package com.air;

import javax.persistence.Embedded;
import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class Student {
	@Id
	private int sid;
	private String sname;
	private long scontact;

	@Embedded
	private Course course;

	public int getSid() {
		return sid;
	}

	public void setSid(int sid) {
		this.sid = sid;
	}

	public String getSname() {
		return sname;
	}

	public void setSname(String sname) {
		this.sname = sname;
	}

	public long getScontact() {
		return scontact;
	}

	public void setScontact(long scontact) {
		this.scontact = scontact;
	}

	public Course getCourse() {
		return course;
	}

	public void setCourse(Course course) {
		this.course = course;
	}

	public Student(int sid, String sname, long scontact) {
		super();
		this.sid = sid;
		this.sname = sname;
		this.scontact = scontact;
	}

	public Student() {
		super();
	}

}
