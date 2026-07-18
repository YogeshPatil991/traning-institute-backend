package com.useraccount.repository;

import com.useraccount.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface DepartmentRepository extends JpaRepository<Department, Integer> {

    public Optional<Department> findByCode(String name);
}
