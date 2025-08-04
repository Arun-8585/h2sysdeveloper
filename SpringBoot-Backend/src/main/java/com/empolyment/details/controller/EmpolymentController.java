package com.empolyment.details.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.empolyment.details.entity.Empolyment;
import com.empolyment.details.repo.EmpolymentRepo;

@CrossOrigin(origins = "http://localhost:3000")


@RestController
public class EmpolymentController {
	@Autowired
	EmpolymentRepo empolymentRepo;

	@PostMapping("/api/save")
	public ResponseEntity<Empolyment> saveEmpolyment(@RequestBody Empolyment empolyment) {
		return new ResponseEntity<>(empolymentRepo.save(empolyment), HttpStatus.CREATED);

	}

	@GetMapping("/api/empolyments")
	public ResponseEntity<List<Empolyment>> getEmpolyments() {
		return new ResponseEntity<>(empolymentRepo.findAll(), HttpStatus.OK);
	}

	@GetMapping("/api/empolyment")
	public ResponseEntity<Empolyment> getEmpolyment(@PathVariable long id) {
		Optional<Empolyment> empolyment = empolymentRepo.findById(id);
		if (empolyment.isPresent()) {
			return new ResponseEntity<>(empolyment.get(), HttpStatus.OK);

		} else {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
	}

	@PutMapping("/api/update")
	public ResponseEntity<Empolyment> updateEmpolyment(@RequestBody Empolyment empolyment) {
		return new ResponseEntity<>(empolymentRepo.save(empolyment), HttpStatus.OK);

	}

	@DeleteMapping("/api/empolyments/{id}")
	public ResponseEntity<Empolyment> deleteEmpolyment(@PathVariable long id) {
		Optional<Empolyment> empolyment = empolymentRepo.findById(id);
		if (empolyment.isPresent()) {
			empolymentRepo.deleteById(id);
			return new ResponseEntity<>(HttpStatus.NO_CONTENT);

		} else {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}

	}

}
