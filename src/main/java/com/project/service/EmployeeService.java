package com.project.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.entity.Employee;
import com.project.repository.EmployeeRepository;

@Service
public class EmployeeService {
	@Autowired
	private EmployeeRepository repository;

	public Employee saveEmployee(Employee employee) {
		return repository.save(employee);
	}

	public long checkLogin(String email, String password) {

		return repository.findByEmailAndPassword(email, password);
	}

	public Employee getProfile(String email) {

		return repository.findByEmail(email).orElse(new Employee());
	}

	public List<Employee> findAll() {

		return repository.findAll();
	}

	public Employee findById(int id) {
		return repository.findById(id).orElse(new Employee());
	}

	public void deleteById(int id) {
		repository.deleteById(id);
	}

}
