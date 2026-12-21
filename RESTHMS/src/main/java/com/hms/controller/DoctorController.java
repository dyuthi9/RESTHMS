package com.hms.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hms.entity.Doctor;
import com.hms.service.DoctorService;

@RestController
@RequestMapping("/hms/api")
public class DoctorController {
	private DoctorService service;

	public DoctorController(DoctorService service) {
		super();
		this.service = service;
	}
	
	@PostMapping
	public ResponseEntity<?> saveDoctor(@RequestBody Doctor doctor){
		Doctor obj = service.saveDoctor(doctor);
		if(obj!=null) {
			return new ResponseEntity<>("Doctor Saved Successfully....",HttpStatus.ACCEPTED);
		}else {
			return new ResponseEntity<>("Error In Saving Doctor....",HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	@GetMapping
	public ResponseEntity<?> fetchAllData(){
		List<Doctor> docList = service.fetchAllData();
		if(docList.isEmpty()) {
			return new ResponseEntity<>("No Doctors",HttpStatus.NO_CONTENT);
		}else {
			return new ResponseEntity<>(docList,HttpStatus.ACCEPTED);
		}
	}
	
	@GetMapping("{id}")
	public ResponseEntity<?> searchDoctor(@PathVariable Integer id){
		Doctor obj=service.searchDoctor(id);
		if(obj!=null) {
			return new ResponseEntity<>(obj,HttpStatus.ACCEPTED);
		}else {
			return new ResponseEntity<>("Invalid Id ....",HttpStatus.NOT_FOUND);
		}
	}
	
	@PutMapping
	public ResponseEntity<?> updateDoctor(@RequestBody Doctor doctor){
		Doctor obj = service.searchDoctor(doctor.getId());
		if(obj!=null) {
			service.saveDoctor(doctor);
			return new ResponseEntity<>("Doctor Updated Successfully....",HttpStatus.ACCEPTED);
		}else {
			return new ResponseEntity<>("Invalid id Details....",HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	@DeleteMapping("{id}")
	public ResponseEntity<?> deleteDoctor(@PathVariable int id){
		Doctor obj=service.searchDoctor(id);
		if(obj.getId()==null) {
			return new ResponseEntity<>("Invalid Id ....",HttpStatus.BAD_REQUEST);
		}else {
			service.deleteDoctor(id);
			return new ResponseEntity<>("Doctor Deleted SuccessFully....",HttpStatus.FOUND);
		}
	}
	
}
