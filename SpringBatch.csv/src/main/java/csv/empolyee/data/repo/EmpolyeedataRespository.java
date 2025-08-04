package csv.empolyee.data.repo;

import java.io.Serializable;

import org.springframework.data.jpa.repository.JpaRepository;

import csv.empolyee.data.entity.EmpolyeeData;

public interface EmpolyeedataRespository extends JpaRepository<EmpolyeeData, Serializable>  {

}
