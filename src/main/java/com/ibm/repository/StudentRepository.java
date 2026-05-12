package com.ibm.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import com.ibm.entity.Student;

@Repository
public interface StudentRepository extends CrudRepository<Student, Integer> {

	//Student getDeptByDepartmentCode(String code);
}
