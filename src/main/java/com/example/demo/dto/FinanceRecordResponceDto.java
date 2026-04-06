package com.example.demo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@AllArgsConstructor
@Data
public class FinanceRecordResponceDto {

    private Double amount;

    private String type;

    private String category;

    private String description;

    private LocalDate date;
}
