package com.klef.fsad.exam.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.klef.fsad.exam.entity.Shipment;
@Repository
public interface ShipmentRepository extends JpaRepository<Shipment, Integer>
{
	

}
