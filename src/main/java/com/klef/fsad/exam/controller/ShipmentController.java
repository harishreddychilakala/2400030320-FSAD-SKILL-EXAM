package com.klef.fsad.exam.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.klef.fsad.exam.entity.Shipment;
import com.klef.fsad.exam.service.ShipmentService;

@RestController
@RequestMapping("/shipmentapi")
@CrossOrigin("*")
public class ShipmentController 
{
	@Autowired
	private ShipmentService service;

	@GetMapping("/")
	public String home()
	{
		return "Shipment Spring Boot REST API";
	}

	@PostMapping("/add")
	public ResponseEntity<String> addShipment(@RequestBody Shipment s)
	{
		String output = service.addShipment(s);
		return ResponseEntity.status(201).body(output);
	}

	@PutMapping("/update")
	public ResponseEntity<String> updateShipment(@RequestBody Shipment s)
	{
		String output = service.updateShipment(s);
		return ResponseEntity.status(200).body(output);
	}
}