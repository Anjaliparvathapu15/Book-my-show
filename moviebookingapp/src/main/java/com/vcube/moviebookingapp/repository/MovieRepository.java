package com.vcube.moviebookingapp.repository;

import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.vcube.moviebookingapp.entity.Movies;

@Repository
public interface MovieRepository extends JpaRepository <Movies,Long> {

}
