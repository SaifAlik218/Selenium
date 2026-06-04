package com.project.eCommerce;

public class CartItem 
{
	private Product product;
	private int quantity;
	
	public CartItem(Product product,int quantity)
	{
		this.product = product;
		this.quantity = quantity;
	}
	public void increaseQty(int qty)
	{
		quantity += qty;
	}
	public void decreaseQty(int qty)
	{
		quantity -= qty;
	}
	public int getProductId()
	{
		return product.getId();
	}
	public double getTotalPrice()
	{
		return product.getPrice()+quantity;
	}
	//Getter
	public int getQuantity()
	{
		return quantity;
	}
	public Product getProduct()
	{
		return product;
	}

}
