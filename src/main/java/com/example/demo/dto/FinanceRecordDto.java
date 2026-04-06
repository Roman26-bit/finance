package com.example.demo.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class FinanceRecordDto {
    @NotNull(message = "amount cannot be null")
    private Double amount;

    @NotBlank(message = "type cannot be null")
    private String type;

    @NotBlank(message = "category cannot be null")
    private String category;

    @NotBlank(message = "description cannot be null")
    private String description;

}
