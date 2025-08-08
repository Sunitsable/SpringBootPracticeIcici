package com.project1.p1.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Reports {
	@Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
	int reportId;
	int reportedId;
	String reportedReason;
	int reportedBy;
	int approvedBy;
	
}
