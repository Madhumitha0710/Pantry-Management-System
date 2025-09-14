package com.example.demo.model;

public class pantrymodel {

	private String id;
	private String name;
	private int quantity;
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	@Override
	public String toString() {
		return "pantrymodel [id=" + id + ", name=" + name + ", quantity=" + quantity + "]";
	}
	
		
}
