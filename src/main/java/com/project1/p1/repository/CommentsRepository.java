package com.project1.p1.repository;

import org.springframework.data.repository.CrudRepository;

import com.project1.p1.entity.Comments;

public interface CommentsRepository extends CrudRepository<Comments,Integer> {

}
