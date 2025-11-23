package com.student.DAO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.student.Connector.Connector;
import com.student.DTO.Student;

public class StudentDAOClass implements StudentDAOInterface{
	
	@Override
	public List<Student> getStudents() {
		// TODO Auto-generated method stub
		Connection con = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		String query = "Select * from student";
		ArrayList<Student> studentList = new ArrayList<>();
		Student s = null;
		try {
			con = Connector.requestConnection();
			ps = con.prepareStatement(query);
			rs =ps.executeQuery();
			while(rs.next()) {
				int sid = rs.getInt(1);
				String name = rs.getString(2);
				long phone = rs.getLong(3);
				String mail = rs.getString(4);
				String branch = rs.getString(5);
				String loc = rs.getString(6);
				s =new Student(sid, name, phone, mail, branch, loc);
				studentList.add(s);
			}
			
			} catch (ClassNotFoundException |SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return studentList;
	}

	@Override
	public Student getStudent(int sid) {
		// TODO Auto-generated method stub
		Student s = null;
		String query = "SELECT * FROM student WHERE sid = ?";
		try {
			Connection con = Connector.requestConnection();
			PreparedStatement ps = con.prepareStatement(query);
			ps.setInt(1, sid);
			ResultSet rs = ps. executeQuery();
			if(rs.next()) {
				int id = rs.getInt(1);       
	            String name = rs.getString(2);
	            long phone = rs.getLong(3);
	            String mail = rs.getString(4);
	            String branch = rs.getString(5);
	            String loc = rs.getString(6);
	            
	            s = new Student(id, name, phone, mail, branch, loc);
			}
			else {
				System.out.println("Failed to Retrieve data");
			}
		}
		catch (ClassNotFoundException |SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return s;
	}

	@Override
	public boolean insertStudent(int sid, String name, long phone, String mail, String branch, String loc) {
		Connection con = null;
		PreparedStatement ps = null;
		String query = "INSERT INTO STUDENT VALUES(?,?,?,?,?,?)";
		int  res =0;
		try {
			con  = Connector.requestConnection();
			ps = con.prepareStatement(query);
			ps.setInt(1,sid);
			ps.setString(2,name);
			ps.setLong(3, phone);
			ps.setString(4, mail);
			ps.setString(5,branch);
			ps.setString(6,loc);
			
			res= ps.executeUpdate();	
		} 
		catch (ClassNotFoundException|SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} 
		if(res>0) {
			return true;
		}
		else {
			return false;
		}
	}
	
	
	@Override
	public boolean updateStudent(Student s) {
		Connection con = null;
		PreparedStatement ps = null;
		String query = "UPDATE STUDENT SET MAIL=? ,PHONE=?,SNAME=?, LOC=?, BRANCH=? WHERE SID=?"; 
		int res =0;
		try {
			con  = Connector.requestConnection();
			ps = con.prepareStatement(query);
			ps.setString(1, s.getMail());
			ps.setInt(2, s.getSid());
			ps.setLong(3, s.getPhone());
			ps.setString(4, s.getName());
			ps.setString(5, s.getLoc());
			ps.setString(6, s.getBranch());
			res = ps.executeUpdate();
			
		}
		catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} 
		if(res>0) {
			return true;
		}
		else {
			return false;
		}
		
	}
	@Override
	public boolean deleteStudent(int sid) {
		Connection con = null;
		PreparedStatement ps = null;
		String query = "DELETE FROM STUDENT WHERE SID=?"; 
		int res =0;
		try {
			con  = Connector.requestConnection();
			ps = con.prepareStatement(query);
			ps.setInt(1, sid);
			res=ps.executeUpdate();
		} catch (ClassNotFoundException|SQLException e) {
			e.printStackTrace();
		}
		if(res>0) {
			return true;
		}
		else {
			return false;
		}	
	}
}