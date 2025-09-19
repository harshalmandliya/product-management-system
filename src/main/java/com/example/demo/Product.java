package com.example.demo;


import org.springframework.stereotype.Component;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
@Entity
public class Product {
public Product(String name, String type, String place, int warranty) {
		this.name = name;
		this.type = type;
		this.place = place;
		this.warrenty = warrenty;
	}

public Product() {
	// TODO Auto-generated constructor stub
}
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private int id;
private String name;
private String type;
private String place;
private int warrenty;
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public String getType() {
	return type;
}
public void setType(String type) {
	this.type = type;
}
public String getPlace() {
	return place;
}
public void setPlace(String place) {
	this.place = place;
}
public int getWarranty() {
	return warrenty;
}
public void setWarranty(int warrenty) {
	this.warrenty = warrenty;
}
@Override
public String toString() {
	return "product [name=" + name + ", type=" + type + ", place=" + place + ", warranty=" + warrenty + "]";
}

public int getId() {
	return id;
}

public void setId(int id) {
	this.id = id;
}

}
