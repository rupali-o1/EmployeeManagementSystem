package com.Service;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Entity.LeaveApplication;
import com.Repository.LeaveApplicationRepository;

@Service		
public class LeaveApplicationService {
	
			
			
			    @Autowired
			    private LeaveApplicationRepository repo;

			    
				

			    public String applyLeave(LeaveApplication leave) {
			        leave.setStatus("pending");
			        repo.save(leave);
			        return "Leave applied successfully";
			    }

			    public List<LeaveApplication> getAllLeaves() {
			        return repo.findAll();
			    }

			    
			    public String cancelLeave(int id) {
			        repo.deleteById(id);
			        return "Leave cancelled successfully";
			    }

			    public String updateLeave(int id, LeaveApplication leave) {
			        LeaveApplication existing = repo.findById(id).orElse(null);
			        if (existing != null) {
			        	existing.setFirstname(leave.getFirstname());
			        	existing.setLastname(leave.getLastname());;
			            existing.setFromdate(leave.getFromdate());
			            existing.setTodate(leave.getTodate());
			            existing.setReason(leave.getReason());
			            repo.save(existing);
			            return "Leave updated successfully";
			        }
			        return "Leave not found";
			    }

			    
			    public String updateLeaveStatus(int id, String status) {
			        LeaveApplication leave = repo.findById(id).orElse(null);
			        if (leave != null) {
			            leave.setStatus(status);
			            repo.save(leave);
			            return "Leave status updated";
			        }
			        return "Leave not found";
			    }
			    
				public List<LeaveApplication>findByEmployee_Empid(int empid)
				{
					return repo.findByEmployee_Empid(empid);
				}

	}

			

			
			

			    








