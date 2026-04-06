package com.example.demo.repo;

import com.example.demo.entity.FinancialRecord;
import com.example.demo.entity.RecordType;
import com.example.demo.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;


public interface FinanceRepo extends JpaRepository<FinancialRecord,Long> {
    Optional<FinancialRecord> findById(Long id);
    List<FinancialRecord> findByUser(User user);

    List<FinancialRecord> findByUserAndType(User user, RecordType type);

    List<FinancialRecord> findByUserAndCategory(User user, String category);

    List<FinancialRecord> findByUserAndDate(User user, LocalDate date);

    @Query("SELECT SUM(f.amount) FROM FinancialRecord f WHERE f.user = :user AND f.type = 'INCOME'")
    Double getTotalIncome(User user);

    @Query("SELECT SUM(f.amount) FROM FinancialRecord f WHERE f.user = :user AND f.type = 'EXPENSE'")
    Double getTotalExpense(User user);

    List<FinancialRecord> findTop5ByUserOrderByDateDesc(User user);
}
