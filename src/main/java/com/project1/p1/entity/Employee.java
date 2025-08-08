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
public class Employee {
     @Id
     @GeneratedValue(strategy=GenerationType.IDENTITY)
     int eid;
     String ename;
     String epassword;
     int isAdmin;
     int isBlocked;
     int edepartmentId;
     int blockedBy;
     Date blockedAt;
     
     
}
