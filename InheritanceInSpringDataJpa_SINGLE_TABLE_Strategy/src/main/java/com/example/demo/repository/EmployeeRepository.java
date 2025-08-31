package com.example.demo.repository;

import java.util.List;

import com.example.demo.entity.Employee;

public interface EmployeeRepository extends BaseRepository<Employee> {
    List<Employee> findByEmpDepartment(String empDepartment);
}
