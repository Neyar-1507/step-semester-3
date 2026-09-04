package com.neyar.step.week4;

public class Item {
	String itemName;
	int stock;
	
	public Item(String itemName, int stock) {
		this.itemName = itemName;
		this.stock = stock;
	}
	
	public void restock(int stock) {
		this.stock+=stock;
	}
	public void display() {
		System.out.printf("%s | Final Stock: %d\n",itemName,stock);
	}
}
