package com.project1.p1.repository;

import org.springframework.data.repository.CrudRepository;

import com.project1.p1.entity.Message;

public interface MessagesRepository extends CrudRepository<Message,Integer>{

}
