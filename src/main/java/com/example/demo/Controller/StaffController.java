package com.example.demo.Controller;
import com.example.demo.model.Staff;
import com.example.demo.service.StaffService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v2/staff")
public class StaffController {
    @Autowired
    private StaffService staffService;

    //Save a staff record to database
    @PostMapping("/save")
    public Staff createStaff(@RequestBody Staff staff){
        Staff result=this.staffService.saveStaffToDatabase(staff);
        return result;
    }

    //Save list staff
    @PostMapping("/saveList")
    public String createMultiStaff(@RequestBody List<Staff> staffList){
        String result=this.staffService.saveMultiStaffToDatabase(staffList);
        return  result;
    }

    //Find by ID
    @GetMapping("/getBy/{id}")
    public Staff getStaffById(@PathVariable Integer id){
        return this.staffService.getStaffById(id);
    }



}
