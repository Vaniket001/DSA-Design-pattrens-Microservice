package com.shopworld;

import java.util.Arrays;
import java.util.List;

import com.shopworld.database.UserDatabase;
import com.shopworld.entities.Order;
import com.shopworld.entities.Product;
import com.shopworld.entities.ProductFactory;
import com.shopworld.entities.UserAccount;

public class ShopWorldApp {

	public static void main(String[] args) {

		UserDatabase userDatabase = UserDatabase.getInstance();
		System.out.println("userDatabase :: " + userDatabase);
		
		ProductFactory productFactory = new ProductFactory();
		
		Product electronicsProduct = productFactory.createProduct("electronics");
		electronicsProduct.displayInfo();
		System.out.println("electronicsProduct ::" + electronicsProduct);
		
		Product clothingProduct = productFactory.createProduct("clothing");
		clothingProduct.displayInfo();
		System.out.println("clothingProduct ::" + clothingProduct);
		
		//Build the User Account
		UserAccount.UserAccountBuilder userBuilder = new  UserAccount.UserAccountBuilder("ANiket", "Aniket@123");
		UserAccount userAccount = userBuilder.build();
		System.out.println("userAccount :: " + userAccount);
		
		//Build the Order
		Order.OrderBuilder orderBuilder = new Order.OrderBuilder("orderId-01",Arrays.asList(electronicsProduct, clothingProduct));
		Order order = orderBuilder.biuld();
		System.out.println("order :: " + order);
	}

}
