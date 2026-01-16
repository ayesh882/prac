package com.yorku.budgettracker.budgettracker.model;
import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Expense {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	
	private String category; // ex: tuition, textbooks, rent
	
	private String description; 
	
	private float amount;
	
	private LocalDate date;

    private String academicTerm; // e.g., Fall 2026
    
    // Constructors, getters, setters
    public Expense() {}
    
    public Expense(String category, String description, float amount, LocalDate date, String academicTerm) {
    	this.category = category;
    	this.description = description;
    	this.amount = amount;
    	this.date = date;
    	this.academicTerm = academicTerm;
    }
    
    public void setAmount(float amount1) {
    	this.amount = amount1;
    }
    
    public void setDate(LocalDate date1) {
    	this.date = date1;
    }
    
    public void setDescription(String description1) {
    	this.description = description1;
    }
    
    public void setCategory(String category1) {
    	this.category = category1;
    }
    
    public void setAcademicTerm(String academicTerm1) {
    	this.academicTerm = academicTerm1;
    }
    
    public float getAmount() {
    	return this.amount;
    }
    
    public LocalDate getDate() {
    	return this.date;
    }
    
    public String getDescription() {
    	return this.description;
    }
    
    public String getCategory() {
    	return this.category;
    }
    
    public String getAcademicTerm() {
    	return this.academicTerm;
    }

	public void setId(Long id2) {
		this.id = id2;
		
	}
	
	public long getId() {
	    return id;
	}
    
}
