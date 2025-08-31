package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.BaseEntity;

public interface BaseEntityRepository extends JpaRepository<BaseEntity, Integer>{

}
