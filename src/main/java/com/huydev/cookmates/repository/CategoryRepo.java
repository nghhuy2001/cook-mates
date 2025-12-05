package com.huydev.cookmates.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.huydev.cookmates.entity.Category;

@Repository
public interface CategoryRepo extends JpaRepository<Category, Long>{

}
