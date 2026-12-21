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

import com.hms.entity.Patient;
import com.hms.service.PatientService;

@RestController
@RequestMapping("/api1")
public class PatientController {
	private PatientService service;

	public PatientController(PatientService service) {
		super();
		this.service = service;
	}
	
	@PostMapping
	public ResponseEntity<?> savePatient(@RequestBody Patient patient){
		Patient obj =service.savePatient(patient);
		if(obj!=null) {
			return new ResponseEntity<>("Patient Saved Successfully",HttpStatus.CREATED);
		}else {
			return new ResponseEntity<>("Error in Saving the Patient",HttpStatus.BAD_REQUEST);
		}
	}
	
	@GetMapping
	public ResponseEntity<?> fetchAllData(){
		List<Patient> ptList = service.fetchAllData();
		if(ptList.isEmpty()) {
			return new ResponseEntity<>("No Patients....",HttpStatus.NOT_FOUND);
		}else {
			return new ResponseEntity<>(ptList,HttpStatus.OK);
		}
	}
	
	@GetMapping("{id}")
	public ResponseEntity<?> searchPatient(@PathVariable Integer id){
		Patient obj = service.searchPatient(id);
		if(obj.getId()==null) {
			return new ResponseEntity<>("Invalid Id",HttpStatus.BAD_REQUEST);
		}else {
			return new ResponseEntity<>(obj,HttpStatus.OK);
		}
	}
	
	@DeleteMapping("{id}")
	public ResponseEntity<?> deletePatient(@PathVariable Integer id){
		Patient obj = service.searchPatient(id);
		if(obj.getId()==null) {
			return new ResponseEntity<>("Invalid Id",HttpStatus.BAD_REQUEST);
		}else {
			service.deletePatient(obj);
			return new ResponseEntity<>("Doctor Deleted SuccessFully ",HttpStatus.OK);
		}
	}
	
	@PutMapping()
	public ResponseEntity<?> updatePatient(@RequestBody Patient patient){
		Patient obj = service.searchPatient(patient.getId());
		if(obj.getId()==null) {
			return new ResponseEntity<>("Invalid Id",HttpStatus.BAD_REQUEST);
		}else {
			service.savePatient(patient);
			return new ResponseEntity<>("Doctor Deleted SuccessFully ",HttpStatus.OK);
		}
	}

}
