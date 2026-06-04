package com.project.eCommerce;

import com.project.eCommerce.CartItem;
import com.project.eCommerce.Product;
import com.project.eCommerce.ProductNotFoundException;

public class CartService {

	private CartItem[] cart = new CartItem[1000];

	private int size = 0;

	// find product manually by index
	private int findProductIndex(int productId) {
		for (int i = 0; i < size; i++) {
			if (cart[i].getProductId() == productId) {
				return i;
			}
		}
		return -1;
	}

	// Add product
	public void addProduct(Product p, int qty) {
		if (qty <= 0) {
			System.out.println("INVALID QUANTITY");
			return;
		}
		
		if(size >= cart.length)
		{
			System.out.println("Cart is full");
			return;
		}
		int index = findProductIndex(p.getId());

		if (index == -1) {
			// product not found present -> add new item
			cart[size] = new CartItem(p, qty);
			size++;
			
		} else {
			//product already present -> increase qty
			cart[index].increaseQty(qty);
		}
		
	}

	// Remove product
	public void removeProduct(int ProductId, int qty) {
		int index = findProductIndex(ProductId);
		if (index == -1) {
			System.out.println("Product not found");
			return;
		}
		// shift element left
		for (int i = 0; i < size - 1; i++) {
			cart[i] = cart[i + 1];
		}
		size--;
	}

	// Update quantity
	public void updateQuantity(int productId, int qty) {
		int index = findProductIndex(productId);
		if (index == -1) {
			System.out.println("Product not found");
			return;
		}
		if (qty <= 0) {
			System.out.println("Invalid quantity");
			return;
		}
		cart[index] = new CartItem(cart[index].getProduct(), qty);
	}

	// Calculate total
	public double getTotal() {
		double total = 0;

		for (int i = 0; i < size; i++) {

			total += cart[i].getTotalPrice();
		}
		return total;
	}

	// Display cart
	public void displayCart() {
		for (int i = 0; i < size; i++) {
			System.out.println(cart[i].getProduct().getName() + " | Qty: " + cart[i].getQuantity() + " | Total: "
					+ cart[i].getTotalPrice());
		}
	}
}
