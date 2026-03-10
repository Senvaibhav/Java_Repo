package org.example.springdemo.repository;

import org.example.springdemo.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {

    Optional<Employee> findByEmailIdAndPhoneNo(String email, Long phoneNo);

     @Query("SELECT e FROM Employee e WHERE e.emailId = :email AND e.phoneNo = :phone")
    Optional<Employee> findByCustomQuery(@Param("email") String email, @Param("phone") Long phone);

}
