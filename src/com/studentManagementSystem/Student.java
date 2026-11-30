package com.studentManagementSystem;

public class Student {

	private String sName;
	private int sId;
	private int sMarks;
	
	public Student(String sName,int sId,int sMarks){
		this.sName = sName;
		this.sId = sId;
		this.sMarks = sMarks;
	}
	
	public void setStudentName(String sName) {
		this.sName = sName;
	}
	public void setStudentMarks(int sMarks) {
		this.sMarks = sMarks;
	}
	
	
	public String getStudentName() {
		return sName;
	}
	public int getStudentId() {
		return sId;
	}
	public int getStudentMarks() {
		return sMarks;
	}
	
	public String calculateGrade() {
		if(sMarks < 0 || sMarks > 100) {
		return ("You Entered Invalid Marks");
		}else if(sMarks >= 91){
			return "S";
		}else if(sMarks >= 81) {
			return "A";
		}else if(sMarks >= 71) {
			return "B";
		}else if(sMarks >= 51) {
			return "C";
		}else if(sMarks >= 41) {
			return "D";
		}else if(sMarks >= 35) {
			return "E";
		}
		else {
			return "F: Failed";
		}
		
	}
				
}

