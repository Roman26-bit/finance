package com.example.demo.mapper;

import com.example.demo.dto.FinanceRecordDto;
import com.example.demo.dto.FinanceRecordResponceDto;
import com.example.demo.entity.FinancialRecord;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface RecordMapper {
    FinancialRecord toFinancialEntity(FinanceRecordDto dto);
    FinanceRecordResponceDto toFinanceResponse(FinancialRecord record);
}
