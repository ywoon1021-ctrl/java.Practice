package com.ky.product;

public class Computer extends Product{

	public int cup;
	protected int ram;
	int hdd;
	
	
	public Computer(String name, int price, int cup, int ram, int hdd) {
		super(name, price);
		this.cup = cup;
		this.ram = ram;
		this.hdd = hdd;
	}
	
	
	
	
	
}
