package com.infusyx.repo;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.QueryHints;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.infusyx.entity.Emp;

import jakarta.persistence.QueryHint;

@Repository
public interface EmpRepo extends JpaRepository<Emp, Integer> {

	@Query("SELECT e FROM Emp e WHERE e.empSalary > :empSalary")
	@QueryHints({ @QueryHint(name = "org.hibernate.readOnly", value = "true"),
			@QueryHint(name = "org.hibernate.fetchSize", value = "3"),
			@QueryHint(name = "org.hibernate.cacheable", value = "true"),
			@QueryHint(name = "jakarta.persistence.cache.retrieveMode", value = "USE"),
			@QueryHint(name = "jakarta.persistence.cache.storeMode", value = "USE"),
			@QueryHint(name = "jakarta.persistence.query.timeout", value = "2000") })
	Page<Emp> findEmpWithSalaryGreaterThan(@Param("empSalary") Double empSalary, Pageable pageable);
//	List<Emp> findEmpWithSalaryGreaterThan(@Param("empSalary") Double empSalary);
	

	/*
	 * Why use @QueryHint? Performance tuning: Reduce DB load, speed up reads.
	 * 
	 * Resource control: Avoid holding huge result sets in memory.
	 * 
	 * Caching strategy: Decide when to hit DB vs use cache.
	 * 
	 * Read-only optimization: Save overhead in persistence context.
	 * 
	 * Timeout safety: Avoid long-running queries blocking threads.
	 */
//	@Query("SELECT e FROM Emp e WHERE e.empName LIKE CONCAT(:empName, '%')")
	@Query("SELECT e FROM Emp e WHERE LOWER(e.empName) LIKE CONCAT(:empName, '%')")
	Page<Emp> findByEmpNameStartsWith(@Param("empName") String empName, Pageable pageable);
}
