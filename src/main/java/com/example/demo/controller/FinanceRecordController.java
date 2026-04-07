package com.example.demo.controller;


import com.example.demo.dto.DashboardResponseDto;
import com.example.demo.dto.FinanceRecordDto;
import com.example.demo.dto.FinanceRecordResponceDto;
import com.example.demo.services.FinanceRecordService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/finance/record")
public class FinanceRecordController {

    private final FinanceRecordService service;


    @PreAuthorize("hasAnyAuthority('READ','WRITE')")
    @PostMapping("/create")
    public ResponseEntity<FinanceRecordResponceDto> createRecord(@Valid @RequestBody FinanceRecordDto dto){
        return ResponseEntity.ok(service.createRecord(dto));
    }

    @PreAuthorize("hasAnyAuthority('READ','WRITE')")
    @GetMapping("/getall")
    public ResponseEntity<List<FinanceRecordResponceDto>> getALLRecords(){
        return ResponseEntity.ok(service.getAllRecords());
    }

    @PreAuthorize("hasAnyAuthority('READ','WRITE')")
    @GetMapping("/by/{id}")
    public ResponseEntity<FinanceRecordResponceDto> getById(@PathVariable Long id){
        return new ResponseEntity<>(service.getById(id), HttpStatus.OK);
    }

    @PreAuthorize("hasAnyAuthority('READ','WRITE','DELETE')")
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteById(@PathVariable Long id){
        return ResponseEntity.ok(service.deleteRecord(id));
    }

    @PreAuthorize("hasAnyAuthority('READ','WRITE')")
    @GetMapping("/filter")
    public ResponseEntity<List<FinanceRecordResponceDto>> filterRecords(
            @RequestParam(required = false) String type,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) LocalDate date
    ) {
        return ResponseEntity.ok(service.filterRecords(type, category, date));
    }


    @GetMapping("/dashboard")
    public ResponseEntity<DashboardResponseDto> getDashboard() {
        return ResponseEntity.ok(service.getDashboard());
    }
}
