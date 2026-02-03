package com.Entity;


	import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Entity;
	import jakarta.persistence.GeneratedValue;
	import jakarta.persistence.GenerationType;
	import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
	@Entity
	public class LeaveApplication {
		@Id
		@GeneratedValue(strategy=GenerationType.IDENTITY)

		int id;
		String firstname;
		String lastname;
		String reason;
		LocalDate fromdate;
		LocalDate todate;
		String status="pending";
		
		@ManyToOne
		@JoinColumn(name="empid")
		@JsonBackReference                       //@JsonIgnoreProperties("leaves") inore leaves record
		Employee employee;

		public LeaveApplication() {
			super();
		}

		public int getId() {
			return id;
		}

		public void setId(int id) {
			this.id = id;
		}

		public String getFirstname() {
			return firstname;
		}

		public void setFirstname(String firstname) {
			this.firstname = firstname;
		}

		public String getLastname() {
			return lastname;
		}

		public void setLastname(String lastname) {
			this.lastname = lastname;
		}

		public String getReason() {
			return reason;
		}

		public void setReason(String reason) {
			this.reason = reason;
		}

		public LocalDate getFromdate() {
			return fromdate;
		}

		public void setFromdate(LocalDate fromdate) {
			this.fromdate = fromdate;
		}

		public LocalDate getTodate() {
			return todate;
		}

		public void setTodate(LocalDate todate) {
			this.todate = todate;
		}

		public String getStatus() {
			return status;
		}

		public void setStatus(String status) {
			this.status = status;
		}

		public Employee getEmployee() {
			return employee;
		}

		public void setEmployee(Employee employee) {
			this.employee = employee;
		}

		
		
}		