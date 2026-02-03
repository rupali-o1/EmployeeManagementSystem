package com.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Entity.Employee;
import com.Repository.EmployeeRepository;

@Service
public class EmployeeService {
	@Autowired
	EmployeeRepository eresp;
	
	//save single record
	public String save(Employee e)
	{
		eresp.save(e);
		return "Employee record added sucessfully";
	}
	
	//find all employee
	public List<Employee>findallemployee()
	{
		return eresp.findAll();
	}
	
	//find  by employee id
	public Employee findByempid(int empid)
	{
		return eresp.findById(empid) .orElse(null);
	}

	//delete employee by id
	public String deletebyid(int empid)
	{
		Employee existingemp=eresp.findById(empid).orElse(null);
		if(existingemp==null)
		{
			return "no matching record found for gievn id";
		}
		else
		{
			eresp.deleteById(empid);

			{
				return "Employee record deleted sucessfully";
			}
		}
	}
	
	//update employee by id
	public String updateempbyid(int empid,Employee newemp)
	{
		Employee existingemp=eresp.findById(empid).orElse(null);
		if(existingemp==null)
		{
			return "No record found for given empid";
		}
		if(newemp.getFirstname()==null   //2
		&& newemp.getLastname()==null    //3
		&& newemp.getAddress()==null    //11
		&&newemp.getContactno()==0      //18   total 18
		&&newemp.getDob()==null        //8
		&&newemp.getDepartment()==null   //4
		&&newemp.getDesignation()==null   //9
		&&newemp.getExp()==0     //10
		&&newemp.getEmail()==null   //6
		&&newemp.getSalary()==0   //5
		&&newemp.getStatus()==null   //13
		&&newemp.getPanno()==null    //17
		&&newemp.getAdharcardno()==0   //16
		&&newemp.getEmpid()==0    //1
		&&newemp.getJoiningdate()==null   //7
		&&newemp.getGender()==null   //12
		&&newemp.getProfile()==null    //14
		&&newemp.getReportingmanager()==null)   //15
		{
			return "no record provided for updation";
		}
		
		if(newemp.getFirstname()!=null)
		{
			existingemp.setFirstname(newemp.getFirstname());
		} //1
		
		if(newemp.getLastname()!=null)
		{
			existingemp.setLastname(newemp.getLastname());
		}//2
		if(newemp.getAddress()!=null)
		{
			existingemp.setAddress(newemp.getAddress());
		}
		if(newemp.getContactno()!=0)
		{
			existingemp.setContactno(newemp.getContactno());
		}
	
		if(newemp.getDob()!=null)
		{
			existingemp.setDob(newemp.getDob());
		}
		if(newemp.getSalary()!=0)
		{
			existingemp.setSalary(newemp.getSalary());
		}
		if(newemp.getStatus()!=null)
		{
			existingemp.setStatus(newemp.getStatus());
		}//7
		if(newemp.getPanno()!=null)
		{
			existingemp.setPanno(newemp.getPanno());
		}
		
		if(newemp.getAdharcardno()!=0)
		{
			existingemp.setAdharcardno(newemp.getAdharcardno());
		}
		if(newemp.getEmpid()!=0)
		{
			existingemp.setEmpid(newemp.getEmpid());
		}
		if(newemp.getJoiningdate()!=null)
		{
			existingemp.setJoiningdate(newemp.getJoiningdate());
		}
		if(newemp.getGender()!=null)
		{
			existingemp.setGender(newemp.getGender());
		}
		if(newemp.getProfile()!=null)
		{
			existingemp.setProfile(newemp.getProfile());
		}
		if(newemp.getReportingmanager()!=null)
		{
			existingemp.setReportingmanager(newemp.getReportingmanager());
		}
		if(newemp.getDepartment()!=null)
		{
			existingemp.setDepartment(newemp.getDepartment());
		}
		if(newemp.getDesignation()!=null)
		{
			existingemp.setDesignation(newemp.getDesignation());
		}
		if(newemp.getEmail()!=null)
		{
			existingemp.setEmail(newemp.getEmail());
		}
		if(newemp.getExp()!=0)
		{
			existingemp.setExp(newemp.getExp());
		}
		eresp.save(existingemp);
		return "Employee record updated sucessfully";
	}
	public List<Employee>findbyfirstname(String firstname)
	{
		return eresp.findByFirstname(firstname);
	}
	public List<Employee>findbylastname(String lastname)
	{
		return eresp.findByLastname(lastname);
	}
	public List<Employee>findbydepartment(String department)
	{
		return eresp.findByDepartment(department);
	}
	
	public List<Employee>findbydesignation(String designation)
	{
		return eresp.findByDesignation(designation);
	}

	public Employee findByEmailAndPassword(String username, String password) {
		// TODO Auto-generated method stub
		return null;
	}
	
	

}

