package com.example.demo.service;


import com.example.demo.model.Staff;
import com.example.demo.repository.StaffRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StaffService implements IStaffService {
    @Autowired
    private StaffRepository staffRepository;

    @Override
    public Staff saveStaffToDatabase(Staff staff) {
        this.staffRepository.save(staff);
        return  staff ;
    }

    @Override
    public  String saveMultiStaffToDatabase(List<Staff> staffList) {
        this.staffRepository.saveAll(staffList);
        return  "success";
    }

    @Override
    public Staff getStaffById(Integer id) {
        return this.staffRepository.findById(id).get();
    }


}
