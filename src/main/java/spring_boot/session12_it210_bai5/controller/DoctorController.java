package spring_boot.session12_it210_bai5.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
import spring_boot.session12_it210_bai5.model.entiity.Doctor;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/doctors")
public class DoctorController {

    @Value("${app.system.name}")
    private String systemName;

    private List<Doctor> doctorList = new ArrayList<>();

    public DoctorController() {
        doctorList.add(new Doctor("D001", "BS. Nguyen Van A", "Noi khoa", 10, "094561279", "Ha Noi", "2020-01-01"));
        doctorList.add(new Doctor("D002", "BS. Tran Thi B", "Nhi khoa", 5, "0123456789", "HCM", "2022-05-15"));
    }

    @GetMapping("/system-info")
    public String getSystemInfo() {
        return "He thong: " + systemName;
    }

    @GetMapping("/list")
    public List<Doctor> getAllDoctors() {
        return doctorList;
    }

    @GetMapping("/search")
    public Doctor findDoctorByPhone(@RequestParam String phone) {
        return doctorList.stream()
                .filter(d -> d.getPhone().equals(phone))
                .findFirst()
                .orElse(null);
    }
}