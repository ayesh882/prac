package com.yorku.budgettracker.budgettracker.repository;
import com.yorku.budgettracker.budgettracker.model.Expense;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {
	List<Expense> findByAcademicTerm(String academicTerm);
}
