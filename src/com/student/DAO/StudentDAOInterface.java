package com.student.DAO;

import java.util.List;

import com.student.DTO.Student;

public interface StudentDAOInterface {
	public List<Student> getStudents();
	public Student getStudent(int sid);
	public boolean insertStudent(int sid, String name, long phone, String mail, String branch, String loc);
	public boolean updateStudent(Student s);
	public boolean deleteStudent(int sid);
	
}
