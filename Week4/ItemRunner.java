package com.neyar.step.week4;

public class ItemRunner {
	public static void main(String[] args) {
		String[] itemNames = {"Samosa", "Tea Powder", "Bread", "Biscuit Packs"};
		int[] stocks = {15,40,8,25};
		
		Item[] items = new Item[4];
		for(int i=0;i<4;i++) {
			items[i] = new Item(itemNames[i],stocks[i]);
			items[i].restock(20);
			items[i].display();
		}
	}
}
