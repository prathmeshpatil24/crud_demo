package com.infusyx.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.infusyx.entity.Emp;
import com.infusyx.exception.InvalidInputExcetion;
import com.infusyx.exception.InvalidPaginationParameterException;
import com.infusyx.repo.EmpRepo;


@Service
public class EmpService {
	
	@Autowired
	private EmpRepo empRepo;
	
	//create new emp
//	public boolean createEmp(Emp emp) {
//		
//		if (emp.getEmpEmail() == null || emp.getEmpName()== null || emp.getEmpPhone()== null) {
//			throw  new RuntimeException("please provide proper emp details");
//		}
//		
//	Emp isCreated = empRepo.save(emp);
//		
//		if (isCreated != null) {
//			return true;
//		}
//		else {
//			return false;
//		}
//	}
	
	public boolean createEmp(Emp emp) {
	    if (emp.getEmpEmail() == null || emp.getEmpName() == null || emp.getEmpPhone() == null) {
	        throw new InvalidInputExcetion("Please provide proper emp details");
	    }

	    Emp isCreated = empRepo.save(emp);
	    return isCreated != null;
	}

	
	//get emp by id
	public Emp getEmpById(Integer empId) {
		
	Emp emp	=empRepo.findById(empId)
		.orElseThrow(()-> new RuntimeException("emp not found with this id:- " + empId));
	
	return emp;
	}
	
	//get all emps
	public List<Emp> getAllEmps() {
		
		List<Emp>empList = empRepo.findAll();
        if (empList.isEmpty()) {
			throw new RuntimeException("No user Found");
		}
        return empList;
	}
	
	//update emp by empId
	
	public Emp updateEmp(Integer empId, Emp emp) {
		
		Emp isExist	=empRepo.findById(empId)
				.orElseThrow(()-> new RuntimeException("emp not found with this id:-" + empId));
		
		if(emp.getEmpName() !=null) {
			isExist.setEmpName(emp.getEmpName());
		}
		
		if(emp.getEmpEmail() !=null) {
			isExist.setEmpEmail(emp.getEmpEmail());
		}
		
		if(emp.getEmpPhone() !=null) {
			isExist.setEmpPhone(emp.getEmpPhone());
		}
		if(emp.getEmpAddress() !=null) {
			isExist.setEmpAddress(emp.getEmpAddress());
		}
		if(emp.getEmpDept() !=null) {
			isExist.setEmpDept(emp.getEmpDept());
		}
		
		return empRepo.save(isExist);		
	}
	
	//delete emp by empid
	public void deleteEmp(Integer empId) {
		Emp isExist	=empRepo.findById(empId)
				.orElseThrow(()-> new RuntimeException("emp not found with this id:-" + empId));
		
		empRepo.delete(isExist);
	}
	
//	public List<Emp> salaryGreaterThan(double salary) {
//	    if (salary <= 0) {
//	        throw new InvalidInputExcetion("Please provide proper emp salary");
//	    }
//	    return empRepo.findEmpWithSalaryGreaterThan(salary);
//	}
	
	public Page<Emp> salaryGreaterThan(double salary,Pageable pageable) {
	    if (salary <= 0) {
	        throw new InvalidInputExcetion("Please provide proper emp salary");
	    }
	    
//	    Pageable pageableRequest = PageRequest.of(
//	            pageable.getPageNumber(),
//	            pageable.getPageSize(),
//	            Sort.by(Sort.Direction.DESC, "salary")
//	        );
	    
//	     sorting by salary DESC only if no sort provided
	   
	    if (pageable.getSort().isUnsorted()) {
	        pageable = PageRequest.of(
	                pageable.getPageNumber(),
	                pageable.getPageSize(),
	                Sort.by(Sort.Direction.DESC, "empSalary")
	        );
	    }
	    
	    Page<Emp> result = empRepo.findEmpWithSalaryGreaterThan(salary, pageable);
	    
	    
	    if (result.isEmpty()) {
			throw new RuntimeException("no emp found with salary greater than " +  salary);
		}
	    
	    List<Emp> employees = result.getContent(); // actual data
	    System.out.println(employees);// print the list of employees
	    
	    long total = result.getTotalElements(); // total count
	    System.out.println("total elements:- " + total );
	    
	    int totalPages = result.getTotalPages(); // total pages
	    System.out.println("total pages:- " +  totalPages);
	    
	    return result;
	}


	public Page<Emp> getEmpByNameStartsWith(String empName, int page, int size, String sortBy, String sortDir) {
		// TODO Auto-generated method stub
		 // Validate pagination params
        
		if (page < 0) {
            throw new InvalidPaginationParameterException("Page index must not be negative");
        }
        if (size <= 0) {
            throw new InvalidPaginationParameterException("Page size must be greater than zero");
        }
        if (!(sortDir.equalsIgnoreCase("asc") || sortDir.equalsIgnoreCase("desc"))) {
            throw new InvalidPaginationParameterException("Sort direction must be 'asc' or 'desc'");
        }
        
		try {
			Sort sort = sortDir.equalsIgnoreCase("asc")?
					Sort.by(sortBy).ascending():
					Sort.by(sortBy).descending();	
			
			Pageable pageable = PageRequest.of(page, size, sort);
	        return empRepo.findByEmpNameStartsWith(empName,pageable);
			
		} catch (IllegalArgumentException  e) {
			// TODO: handle exception
			throw new InvalidPaginationParameterException("Invalid sort field: " + sortBy);
		}
		catch (Exception e) {
			// TODO: handle exception
			throw e;
		}
		

		
	}


}
