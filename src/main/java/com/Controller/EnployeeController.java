package com.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.Entity.Employee;
import com.Service.EmployeeService;

@RestController
@CrossOrigin
public class EnployeeController {
	@Autowired
	EmployeeService service;
	
	@PostMapping("/addemp")
	public String save(@RequestBody Employee e)
	{
		return service.save(e);
	}

	@GetMapping("/findallemp")
	public List<Employee>findallemployee()
	{
		return service.findallemployee();
	}
	
	@GetMapping("/findbyempid")
	public Employee findByempid(@RequestParam int empid)
	{
		return service.findByempid(empid);
	}
	
	@DeleteMapping("/deleteempid")
	public String deletebyid(int empid)
	{
		return service.deletebyid(empid);
	}
	
	@PutMapping("/updateemp")
	public String updateempbyid(@RequestParam int empid,@RequestBody Employee newemp)
	{
		return service.updateempbyid(empid, newemp);
	}
	
	@GetMapping("/findbyfirstname")
	public List<Employee>findbyfirstname(@RequestParam String firstname)
	{
	     return service.findbyfirstname(firstname);
	}
	@GetMapping("/findbylastname")
	public List<Employee>findbylastname(@RequestParam String lastname)
	{
	     return service.findbylastname(lastname);
	}
	@GetMapping("/findbydept")
	public List<Employee>findbydepartment(@RequestParam String department)
	{
	     return service.findbydepartment(department);
	}
	@GetMapping("/findbydesignation")
	public List<Employee>findbydesignation(@RequestParam String designation)
	{
	     return service.findbydesignation(designation);
	}
	

	
}
