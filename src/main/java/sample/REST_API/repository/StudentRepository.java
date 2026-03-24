package sample.REST_API.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import sample.REST_API.model.Student;

public interface StudentRepository extends JpaRepository<Student,Integer>{
	
}