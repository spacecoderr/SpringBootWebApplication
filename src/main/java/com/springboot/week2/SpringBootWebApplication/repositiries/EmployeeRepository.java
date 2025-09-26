package com.springboot.week2.SpringBootWebApplication.repositiries;

import com.springboot.week2.SpringBootWebApplication.entities.EmployeeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepository extends JpaRepository<EmployeeEntity,Long> {

}
