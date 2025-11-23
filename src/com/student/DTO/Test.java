package com.student.DTO;

import java.util.List;
import java.util.Scanner;

import com.student.DAO.StudentDAOClass;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		StudentDAOClass sdao = new StudentDAOClass();
		List<Student> studentList = sdao.getStudents();
		for(Student s: studentList) {
			System.out.println(s);
		}
		System.out.println();
		System.out.print("Enter Student id:");
		int sid = sc.nextInt();
		Student s = sdao.getStudent(sid);
		System.out.println(s);
		
		
		System.out.println("Do you like to update record?");
		String choice = sc.next();
		if(choice.equalsIgnoreCase("y")) {
			System.out.print("Enter Student id:");
			int sid1 = sc.nextInt();
			s.setSid(sid1);
			System.out.println("Enter the your Mail ID:");
			String mail = sc.next();
			s.setMail(mail);
			System.out.println("Enter the your Phone no:");
		    long phone = sc.nextLong();
		    s.setPhone(phone);
		    System.out.println("Enter the your Branch:");
			String branch = sc.next();
			s.setBranch(branch);
			System.out.println("Enter the your name:");
			String name = sc.next();
			s.setName(name);
			System.out.println("Enter the your Location:");
			String loc = sc.next();
			s.setLoc(loc);
			boolean update = sdao.updateStudent(s);
			System.out.println("Updated Successfully");
		}
		else {
			System.out.println("Fine you can Proceed");
		}
		
		System.out.println("Do you like to insert record?");
		String reply = sc.next();
		if(reply.equalsIgnoreCase("y")) {
			System.out.println("Enter the Student id:");
			int id = sc.nextInt();
			System.out.println("Enter the Student name:");
			String name = sc.next();
			System.out.println("Enter the Student Phone no:");
		    long phone = sc.nextLong();
		    System.out.println("Enter the Student Mail ID:");
			String mail = sc.next();
			System.out.println("Enter the Student Branch:");
			String branch = sc.next();
			System.out.println("Enter the Student Location:");
			String loc = sc.next();
			boolean i = sdao.insertStudent(id, name, phone, mail, branch, loc);
			System.out.println("Data inserted Successfully");
			System.out.println(studentList);
		}
		else {
			System.out.println("Thank you");
		}
		
		System.out.println("Do you like to Delete Data?");
		String re = sc.next();
		if(re.equalsIgnoreCase("y")) {
			System.out.println("Enter the Student id:");
			int student_id = sc.nextInt();
			boolean res = sdao.deleteStudent(student_id);
			System.out.println("Record Deleted Successfully");
			System.out.print(studentList);

		}
	}

}
