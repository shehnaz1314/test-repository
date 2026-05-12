package com.ibm.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data @AllArgsConstructor @NoArgsConstructor
public class StudentDto {


	private Integer id;
	private String stName;
	private String deptName;
}
