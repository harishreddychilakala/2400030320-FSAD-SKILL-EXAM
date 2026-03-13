package com.klef.fsad.exam.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="shipment_table")
public class Shipment 
{
  @Id
  @Column(name="shipment_id")
  private int shipmentId;

  @Column(name="shipment_name", length=50, nullable=false)
  private String name;

  @Column(name="shipment_date", length=30, nullable=false)
  private String date;

  @Column(name="shipment_status", length=30, nullable=false)
  private String status;

  @Column(name="shipment_source", length=50, nullable=false)
  private String source;

  @Column(name="shipment_destination", length=50, nullable=false)
  private String destination;

  public int getShipmentId() {
    return shipmentId;
  }

  public void setShipmentId(int shipmentId) {
    this.shipmentId = shipmentId;
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public String getDate() {
    return date;
  }

  public void setDate(String date) {
    this.date = date;
  }

  public String getStatus() {
    return status;
  }

  public void setStatus(String status) {
    this.status = status;
  }

  public String getSource() {
    return source;
  }

  public void setSource(String source) {
    this.source = source;
  }

  public String getDestination() {
    return destination;
  }

  public void setDestination(String destination) {
    this.destination = destination;
  }

  @Override
  public String toString() {
    return "Shipment [shipmentId=" + shipmentId + ", name=" + name + ", date=" + date + 
           ", status=" + status + ", source=" + source + ", destination=" + destination + "]";
  }
}