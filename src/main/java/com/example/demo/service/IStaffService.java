package com.example.demo.service;

import com.example.demo.model.Staff;

import java.util.List;

public interface IStaffService {
    Staff saveStaffToDatabase(Staff staff);
    String saveMultiStaffToDatabase(List<Staff> staffList);
    Staff getStaffById(Integer id);
}
