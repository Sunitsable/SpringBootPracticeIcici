package com.project1.p1.repository;

import org.springframework.data.repository.CrudRepository;

import com.project1.p1.entity.Post;

public interface PostRepository extends CrudRepository<Post,Integer>{

}
