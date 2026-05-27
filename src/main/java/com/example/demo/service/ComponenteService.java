package com.example.demo.service;


import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demo.model.Componente;
import com.example.demo.repository.ComponenteRepository;
import jakarta.transaction.Transactional;

@Service
@Transactional
public class ComponenteService {
    @Autowired
	private ComponenteRepository repo;

	public List<Componente> getAll() {
		return repo.findAll();
	}

}

