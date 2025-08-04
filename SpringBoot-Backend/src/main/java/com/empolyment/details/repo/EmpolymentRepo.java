package com.empolyment.details.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.empolyment.details.entity.Empolyment;

public interface EmpolymentRepo extends JpaRepository<Empolyment,Long>{
	

}
