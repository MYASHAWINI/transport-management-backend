package com.example.transport.service;

import com.example.transport.entity.Attendance;
import com.example.transport.repository.AttendanceRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AttendanceService {
    private final AttendanceRepository repository;

    public AttendanceService(AttendanceRepository repository) {
        this.repository = repository;
    }

    public List<Attendance> getAllAttendance() {
        return repository.findAll();
    }

    public Attendance createAttendance(Attendance attendance) {
        return repository.save(attendance);
    }
}
