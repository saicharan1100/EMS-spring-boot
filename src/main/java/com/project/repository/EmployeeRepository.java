package com.project.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.project.entity.Employee;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
	@Query("select count(*) from Employee where email=:email and password=:password")
	public long findByEmailAndPassword(String email, String password);

	public Optional<Employee> findByEmail(String email);

}
