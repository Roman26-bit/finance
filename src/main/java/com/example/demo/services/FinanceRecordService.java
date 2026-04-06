package com.example.demo.services;

import com.example.demo.dto.DashboardResponseDto;
import com.example.demo.dto.FinanceRecordDto;
import com.example.demo.dto.FinanceRecordResponceDto;
import com.example.demo.entity.FinancialRecord;
import com.example.demo.entity.RecordType;
import com.example.demo.entity.User;
import com.example.demo.exception.UserNotFoundException;
import com.example.demo.mapper.RecordMapper;
import com.example.demo.repo.FinanceRepo;
import com.example.demo.repo.UserRepo;
import lombok.AllArgsConstructor;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


@Service
@AllArgsConstructor
public class FinanceRecordService {

    private final FinanceRepo financeRepo;
    private final RecordMapper recordMapper;
    private final UserRepo userRepo;

    public FinanceRecordResponceDto createRecord(FinanceRecordDto dto){
        FinancialRecord record = recordMapper.toFinancialEntity(dto);
        record.setDate(LocalDate.now());
        String userId = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepo.findByUserId(userId)
                .orElseThrow(() -> new UserNotFoundException("user is not found with this id"));
        record.setUser(user);
        FinancialRecord saved = financeRepo.save(record);

        return recordMapper.toFinanceResponse(saved);
    }

    public List<FinanceRecordResponceDto> getAllRecords(){
        return financeRepo.findAll()
                .stream()
                .map(recordMapper :: toFinanceResponse)
                .toList();
    }

    public FinanceRecordResponceDto getById(Long id){
        FinancialRecord record = financeRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Record not found with id: " + id));
        return recordMapper.toFinanceResponse(record);
    }

    public String deleteRecord(Long id){
        FinancialRecord record = financeRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Record not found with id: " + id));
        financeRepo.delete(record);
        return "record deleted successfully";
    }


    public List<FinanceRecordResponceDto> filterRecords(String type,
                                                        String category,
                                                        LocalDate date) {

        String userId = SecurityContextHolder.getContext().getAuthentication().getName();

        User user = userRepo.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        List<FinancialRecord> records;

        if (type != null) {
            records = financeRepo.findByUserAndType(user,
                    RecordType.valueOf(type.toUpperCase()));

        } else if (category != null) {
            records = financeRepo.findByUserAndCategory(user, category);

        } else if (date != null) {
            records = financeRepo.findByUserAndDate(user, date);

        } else {
            records = financeRepo.findByUser(user);
        }

        return records.stream()
                .map(recordMapper::toFinanceResponse)
                .toList();
        }

    public DashboardResponseDto getDashboard() {

        String userId = SecurityContextHolder.getContext().getAuthentication().getName();

        User user = userRepo.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Double income = financeRepo.getTotalIncome(user);
        Double expense = financeRepo.getTotalExpense(user);

        income = (income == null) ? 0 : income;
        expense = (expense == null) ? 0 : expense;

        Double netBalance = income - expense;

        List<FinancialRecord> records = financeRepo.findByUser(user);

        Map<String, Double> categoryTotals = records.stream()
                .collect(Collectors.groupingBy(
                        FinancialRecord::getCategory,
                        Collectors.summingDouble(FinancialRecord::getAmount)
                ));


        List<FinanceRecordResponceDto> recent = financeRepo
                .findTop5ByUserOrderByDateDesc(user)
                .stream()
                .map(recordMapper::toFinanceResponse)
                .toList();

        return new DashboardResponseDto(
                income,
                expense,
                netBalance,
                categoryTotals,
                recent
        );
    }
}
