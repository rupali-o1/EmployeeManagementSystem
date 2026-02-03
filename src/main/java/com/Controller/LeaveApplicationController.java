package com.Controller;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.Entity.LeaveApplication;
import com.Service.LeaveApplicationService;

	import org.springframework.web.bind.annotation.RestController;
	@CrossOrigin("*")
	@RestController
	public class LeaveApplicationController {
			

		

		 	@Autowired
		    private LeaveApplicationService service;

		    @PostMapping("/applyLeave")
		    public String applyLeave(@RequestBody LeaveApplication leave) {
		        return service.applyLeave(leave);
		    }

		    @GetMapping("/getAllLeaves")
		    public List<LeaveApplication> getAllLeaves() {
		        return service.getAllLeaves();
		    }

		    
		    @DeleteMapping("/cancelLeave")   //delete with id
		    public String cancelLeave(@RequestParam int id) {
		        return service.cancelLeave(id);
		    }

		    @PutMapping("/updateLeave")
		    public String updateLeave(
		            @RequestParam int id,
		            @RequestBody LeaveApplication leave) {
		        return service.updateLeave(id, leave);
		    }

		    @PutMapping("/updateLeaveStatus")
		    public String updateLeaveStatus(
		            @RequestParam int id,
		            @RequestParam String status) {
		        return service.updateLeaveStatus(id, status);
		    }
		    
		    @GetMapping("/findleavesbyempid")
			public List<LeaveApplication>findByEmployee_Empid(int empid)
			{
		    	 return service.findByEmployee_Empid(empid);
			}


}

		

	
	
	//when status not defined
//	public String updateLeaveStatus(int id, String status) {
//
//	    LeaveApplication leave = repo.findById(id)
//	        .orElseThrow(() -> new RuntimeException("Leave not found"));
//
//	    if (leave.getStatus() == null) {
//	        leave.setStatus("pending");
//	    }
//
//	    leave.setStatus(status.toLowerCase());
//	    repo.save(leave);
//
//	    return "Leave status updated successfully";
//	}





