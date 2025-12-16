package com.attendx.controller;

import com.attendx.model.Attendance;
import com.attendx.repository.AttendanceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/attendance")
@CrossOrigin(origins = "*")
public class AttendanceController {

    @Autowired
    private AttendanceRepository repository;

    // Mark attendance
    @PostMapping("/mark")
    public Attendance markAttendance(@RequestBody Attendance attendance) {
        System.out.println("ROLL = " + attendance.getStudentRoll());
        System.out.println("NAME = " + attendance.getStudentName());
        System.out.println("STATUS = " + attendance.getStatus());

        attendance.setDate(LocalDate.now());
        return repository.save(attendance);
    }

    // Get all attendance records
    @GetMapping("/all")
    public List<Attendance> getAllAttendance() {
        return repository.findAll();
    }

    // Get attendance by student roll number
    @GetMapping("/student/{roll}")
    public List<Attendance> getByStudentRoll(@PathVariable String roll) {
        return repository.findByStudentRoll(roll);
    }

    // Get attendance by date
    @GetMapping("/date/{date}")
    public List<Attendance> getByDate(@PathVariable String date) {
        LocalDate d = LocalDate.parse(date);
        return repository.findByDate(d);
    }
}
