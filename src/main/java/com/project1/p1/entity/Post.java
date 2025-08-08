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
public class Post {
     @Id
     @GeneratedValue(strategy=GenerationType.IDENTITY)
     int postId;
     int postStatus;
     Date createdAt;
     int NumberOfLikes;
     int postedBy;
	 Date modifiedAt;
	 int modifiedBy;
     
     
}
