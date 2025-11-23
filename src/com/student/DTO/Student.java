package com.student.DTO;

public class Student
{
	//Instance variables
	private int sid;
	private String name;
	private long phone;
	private String mail;
	private String branch;
	private String loc;
	
	
	//Default Constructor
	public Student() {
		
	}

	//parameterized Constructor
	public Student(int sid, String name, long phone, String mail, String branch, String loc) {
		super();
		this.sid = sid;
		this.name = name;
		this.phone = phone;
		this.mail = mail;
		this.branch = branch;
		this.loc = loc;
	}

	
	//Getters and Setters
	public int getSid() {
		return sid;
	}

	public void setSid(int sid) {
		this.sid = sid;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public long getPhone() {
		return phone;
	}

	public void setPhone(long phone) {
		this.phone = phone;
	}

	public String getMail() {
		return mail;
	}

	public void setMail(String mail) {
		this.mail = mail;
	}

	public String getBranch() {
		return branch;
	}

	public void setBranch(String branch) {
		this.branch = branch;
	}

	public String getLoc() {
		return loc;
	}

	public void setLoc(String loc) {
		this.loc = loc;
	}
	
	public String toString() {
		return "["+sid+" "+name+" "+phone+" "+mail+" "+branch+" "+loc+" "+"]";
	}
	
}
