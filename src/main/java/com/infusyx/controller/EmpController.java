package com.infusyx.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.infusyx.entity.Emp;
import com.infusyx.service.EmpService;
import com.infusyx.utils.ApiResponseUtil;

@RestController
@RequestMapping("/api")
public class EmpController {

	@Autowired
	private EmpService empService;

	@PostMapping("/createEmp")
	public ResponseEntity<?> createNewEmp(@RequestBody Emp createNewEmp) {

		// Validate request body fields
		if (createNewEmp.getEmpName() == null || createNewEmp.getEmpEmail() == null) {
			return ApiResponseUtil.error(HttpStatus.BAD_REQUEST, "Please provide proper emp details", createNewEmp);
		}

		boolean isCreated = empService.createEmp(createNewEmp);

		if (isCreated) {
			return ApiResponseUtil.success(HttpStatus.OK, "Employee created successfully", createNewEmp);
		}

		return ApiResponseUtil.error(HttpStatus.BAD_REQUEST, "Employee could not be created", createNewEmp);
	}

	@GetMapping("/getById/{empId}")
	public ResponseEntity<?> getEmpById(@PathVariable Integer empId) {

		if (empId <= 0 || empId == null) {
			return ApiResponseUtil.error(HttpStatus.BAD_REQUEST, "Please provide proper id", empId);
		}

		Emp emp = empService.getEmpById(empId);

		String messageString = "Emp details with id :" + empId + " found successfully";

		return ApiResponseUtil.success(HttpStatus.OK, messageString, emp);

	}

	@GetMapping("/getAllEmps")
	public ResponseEntity<?> getAllEmps() {

		List<Emp> empList = empService.getAllEmps();

		if (empList.isEmpty()) {
			return ApiResponseUtil.error(HttpStatus.BAD_REQUEST, "Emp list is empty", empList);
		}

		return ApiResponseUtil.success(HttpStatus.OK, "List of Emp", empList);
	}

	@PutMapping("/updateEmpById/{id}")
	public ResponseEntity<?> updateEmp(@PathVariable Integer id, @RequestBody Emp emp) {

		if (id <= 0 || id == null) {
			return ApiResponseUtil.error(HttpStatus.BAD_REQUEST, "Please provide proper id", id);
		}

		Emp updatedEmp = empService.updateEmp(id, emp);

		String message = "Emp details of id :" + id + " updated successfully";

		return ApiResponseUtil.success(HttpStatus.OK, message, updatedEmp);

	}

	@DeleteMapping("/deleteEmpById/{id}")
	public ResponseEntity<?> deleteEmpById(@PathVariable Integer id) {
		if (id <= 0 || id == null) {
			return ApiResponseUtil.error(HttpStatus.BAD_REQUEST, "Please provide proper id", id);
		}

		String message = "Emp details of id :" + id + " deleted successfully";

		return ApiResponseUtil.success(HttpStatus.OK, message, null);
	}

//	@GetMapping("/getEmpWithSalaryGreaterThan/{salary}")
//	public ResponseEntity<?> getEmpWithSalaryGreaterThan(@PathVariable double salary) {
//		List<Emp> empList = empService.salaryGreaterThan(salary);
//
//		if (empList.isEmpty()) {
//			String message = "No employees found with salary greater than " + salary;
//			return ApiResponseUtil.error(HttpStatus.NOT_FOUND, message, null);
//		}
//
//		String message = "List of employees with salary greater than " + salary;
//
//		return ApiResponseUtil.success(HttpStatus.OK, message, empList);
//	}
	
	@GetMapping("/getEmpWithSalaryGreaterThan/{salary}")
	public ResponseEntity<?> getEmpWithSalaryGreaterThan(
	        @PathVariable double salary,
	        Pageable pageable
	       // @RequestParam(defaultValue = "0") int page,
	        //@RequestParam(defaultValue = "5") int size,
	        //@RequestParam(defaultValue = "salary,desc") String sort
	        
			) {  // <-- Spring injects page, size, sort automatically

		  // split sort into field and direction
//	    String[] sortParams = sort.split(",");
//	    Sort.Direction direction = Sort.Direction.fromString(sortParams[1]);
//	    Pageable pageableRequest = PageRequest.of(page, size, Sort.by(direction, sortParams[0]));
		
		
//		Page<Emp> empList = empService.salaryGreaterThan(salary, pageableRequest);

		Page<Emp> empList = empService.salaryGreaterThan(salary, pageable);
		
	    if (empList.isEmpty()) {
	        String message = "No employees found with salary greater than " + salary;
	        return ApiResponseUtil.error(HttpStatus.NOT_FOUND, message, null);
	    }

	    String message = "List of employees with salary greater than " + salary;
	    return ApiResponseUtil.success(HttpStatus.OK, message, empList);
	}
	
	
	@GetMapping("/getEmpByNameStartsWith/{empName}")
	public ResponseEntity<?> getEmpByNameStartsWith(
			@PathVariable String empName,
			@RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String sortDir)
	{
		
		 if (empName.isEmpty() || empName == null) {
		        return ApiResponseUtil.error(HttpStatus.BAD_REQUEST, "Please provide proper details", null);
		    }
		 
		 Page<Emp> empPage = empService.getEmpByNameStartsWith(empName,page,size,sortBy,sortDir);
		 
		
		return  ApiResponseUtil.success(HttpStatus.OK, "Employees fetched successfully", empPage);
	}


}
