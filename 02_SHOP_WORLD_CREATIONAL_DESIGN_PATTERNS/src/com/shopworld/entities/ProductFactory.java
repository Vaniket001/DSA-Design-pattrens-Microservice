package com.shopworld.entities;

public class ProductFactory {

	public Product createProduct(String category) {
		
		switch(category.toLowerCase()){
		case "electronics" :
			return new ElectronicProduct();
		case "clothing":
			return new ClothingProduct();
		default:
			throw new IllegalArgumentException("No such category is present : " + category);
		}
		
	}
}
