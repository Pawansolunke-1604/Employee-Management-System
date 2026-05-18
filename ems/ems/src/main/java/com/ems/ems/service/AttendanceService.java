package com.ems.ems.service;

import com.ems.ems.dto.AttendanceRequestDTO;
import com.ems.ems.dto.AttendanceResponseDTO;
import com.ems.ems.entity.Attendance;
import com.ems.ems.entity.Employee;
import com.ems.ems.repository.AttendanceRepository;
import com.ems.ems.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class AttendanceService {

    @Autowired
    private AttendanceRepository attendanceRepository;

    @Autowired
    private  EmployeeRepository employeeRepository;

    public AttendanceResponseDTO markAttendance(AttendanceRequestDTO requestDTO){

        // find employees
        Employee employee = employeeRepository.findById(requestDTO.getEmployeeId())
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        //create  attendance entity
        Attendance attendance = new Attendance();

        attendance.setEmployee(employee);
        attendance.setDate(requestDTO.getDate());
        attendance.setStatus(requestDTO.getStatus());
        attendance.setCheckIn(requestDTO.getCheckIn());
        attendance.setCheckOut(requestDTO.getCheckOut());

        //save attendance
        Attendance savedAttendance =attendanceRepository.save(attendance);

        //convert entity into dto
        AttendanceResponseDTO responseDTO = new AttendanceResponseDTO();

        responseDTO.setId(savedAttendance.getId());
        responseDTO.setEmployeeId((savedAttendance.getEmployee().getId()));
        responseDTO.setEmployeeName(
                savedAttendance.getEmployee().getFirstName() + " " +
                        savedAttendance.getEmployee().getLastName()
        );
        responseDTO.setDate(savedAttendance.getDate());
        responseDTO.setStatus(savedAttendance.getStatus());
        responseDTO.setCheckIn(savedAttendance.getCheckIn());
        responseDTO.setCheckOut(savedAttendance.getCheckOut());

        return responseDTO;


    }
    //  get all attendance
    public List<AttendanceResponseDTO> getAllAttendance(){
        List<Attendance> attendanceList = attendanceRepository.findAll();

        return attendanceList.stream().map(attendance -> {
            AttendanceResponseDTO dto = new AttendanceResponseDTO();

            dto.setId(attendance.getId());
            dto.setEmployeeId(attendance.getEmployee().getId());
            dto.setEmployeeName(
                    attendance.getEmployee().getFirstName() + " " +
                            attendance.getEmployee().getLastName()
            );
            dto.setDate(attendance.getDate());
            dto.setStatus(attendance.getStatus());
            dto.setCheckIn(attendance.getCheckIn());
            dto.setCheckOut(attendance.getCheckOut());

            return dto;
        }).toList();
    }

    //get employee attendance
    public List<AttendanceResponseDTO> getAttendanceByEmployee(Long employeeId){

        List<Attendance> attendanceList = attendanceRepository.findByEmployeeId(employeeId);

        return attendanceList.stream().map(attendance -> {

            AttendanceResponseDTO dto = new AttendanceResponseDTO();

            dto.setId(attendance.getId());
            dto.setEmployeeId(attendance.getEmployee().getId());
            dto.setEmployeeName(
                    attendance.getEmployee().getFirstName() + " " +
                            attendance.getEmployee().getLastName()
            );
            dto.setDate(attendance.getDate());
            dto.setStatus(attendance.getStatus());
            dto.setCheckIn(attendance.getCheckIn());
            dto.setCheckOut(attendance.getCheckOut());

            return dto;
        }).toList();

    }

    public List<AttendanceResponseDTO> getMyAttendance(){

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        String email = authentication.getName();

        Employee employee = employeeRepository
                .findByEmailAndStatus(email,"ACTIVE")
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        List<Attendance> attendanceList =
                attendanceRepository.findByEmployeeId(employee.getId());

        return attendanceList.stream()
                .map(this::mapToResponseDTO)
                .toList();
    }

    // MAPPING METHOD
    private AttendanceResponseDTO mapToResponseDTO(Attendance attendance) {

        AttendanceResponseDTO dto = new AttendanceResponseDTO();

        dto.setId(attendance.getId());
        dto.setEmployeeId(attendance.getEmployee().getId());
        dto.setEmployeeName(
                attendance.getEmployee().getFirstName() + " " +
                        attendance.getEmployee().getLastName()
        );
        dto.setDate(attendance.getDate());
        dto.setStatus(attendance.getStatus());
        dto.setCheckIn(attendance.getCheckIn());
        dto.setCheckOut(attendance.getCheckOut());

        return dto;
    }
}
