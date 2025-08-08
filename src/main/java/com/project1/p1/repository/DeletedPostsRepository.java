package com.project1.p1.repository;

import org.springframework.data.repository.CrudRepository;

import com.project1.p1.entity.DeletedPosts;

public interface DeletedPostsRepository extends CrudRepository<DeletedPosts,Integer>{

}
