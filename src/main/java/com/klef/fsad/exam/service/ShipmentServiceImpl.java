package com.klef.fsad.exam.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.fsad.exam.entity.Shipment;
import com.klef.fsad.exam.repository.ShipmentRepository;

@Service
public class ShipmentServiceImpl implements ShipmentService
{
	@Autowired
	private ShipmentRepository repository;

	@Override
	public String addShipment(Shipment shipment) 
	{
		repository.save(shipment);
		return "Shipment Added Successfully";
	}

	@Override
	public String updateShipment(Shipment shipment) 
	{
		Optional<Shipment> optionalshipment = repository.findById(shipment.getShipmentId());

		if(optionalshipment.isPresent())
		{
			Shipment s = optionalshipment.get();

			s.setName(shipment.getName());
			s.setDate(shipment.getDate());
			s.setStatus(shipment.getStatus());
			s.setSource(shipment.getSource());
			s.setDestination(shipment.getDestination());

			repository.save(s);

			return "Shipment Updated Successfully";
		}
		else
		{
			return "Shipment Id Not Found to Update";
		}
	}
}