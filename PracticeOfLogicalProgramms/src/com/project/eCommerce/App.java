package com.project.eCommerce;

import com.project.eCommerce.CartItem;
import com.project.eCommerce.Product;
import com.project.eCommerce.ProductNotFoundException;
import com.project.eCommerce.CartService;

public class App {

	public static void main(String[] args) {
		CartService cart = new CartService();
		Product p1 = new Product(01, "Soap", 54.4);
		Product p2 = new Product(02, "bat", 900.4);

		cart.addProduct(p1, 1);
		cart.addProduct(p2, 3);

		cart.addProduct(p2, 1);

		cart.displayCart();

		System.out.println("Total: " + cart.getTotal());

		cart.removeProduct(1, 2);
		cart.displayCart();

	}

}
