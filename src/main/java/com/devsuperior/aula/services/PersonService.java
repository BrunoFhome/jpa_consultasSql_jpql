package com.devsuperior.aula.services;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.devsuperior.aula.dto.PersonDepartmentDTO;
import com.devsuperior.aula.entities.Department;
import com.devsuperior.aula.entities.Person;
import com.devsuperior.aula.repositories.PersonRepository;

@Service
public class PersonService {
	
	@Autowired
	private PersonRepository repository;
	
	public PersonDepartmentDTO insert(PersonDepartmentDTO dto) {
		//Copiar dados do DTO para as Entidades
		Person entity = new Person();
		entity.setName(dto.getName());
		entity.setSalary(dto.getSalary());
		
		Department dept = new Department();
		dept.setId(dto.getDepartment().getId());
		//associar pessoa com departamento
		entity.setDepartment(dept);
		
		entity = repository.save(entity);
		
		return new PersonDepartmentDTO(entity);
	}
	@Transactional(readOnly = true)
	public Page<PersonDepartmentDTO> findAll(Pageable pageable){
		Page<Person> result = repository.findAll(pageable);
		return result.map(x -> new PersonDepartmentDTO(x));
	}
}
