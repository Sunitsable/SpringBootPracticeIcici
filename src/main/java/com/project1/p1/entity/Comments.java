package com.project1.p1.entity;

import java.util.Date;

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
public class Comments {
	@Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
	int commentId;
	int postId;
	Date commentedAt;
	String commentmessage;
	int commentedBy;
	
	
	
	
}
