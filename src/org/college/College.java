package org.college;

public class College extends Dept{
		public void collegeName() {
			System.out.println("College name is VCET");
		}
		public void collegeCode() {
			System.out.println("College Code is 1363");
		}
		public void collegeRank() {
			System.out.println("College Rank is 10");
		}		
		
		public static void main(String[] args) {
			College c = new College();
			c.collegeName();
			c.collegeCode();
			c.collegeRank();
			c.studentName();
			c.studentId();
			c.studentDept();
			c.hostelName();
			c.deptName();
		}
}
