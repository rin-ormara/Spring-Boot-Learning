package com.example.demo.repository;


import com.example.demo.model.Staff;
import org.springframework.stereotype.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

@Repository
public interface StaffRepository  extends JpaRepository<Staff, Integer>{

}
