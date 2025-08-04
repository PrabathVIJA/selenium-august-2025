package org.automation.pom.objects;

import java.io.IOException;

import org.automation.pom.utils.JacksonUtils;

public class Product {
	
	private int id;
	private String name;
	public Product()
	{
		
	}
	
	public Product(int id) throws IOException
	{
	Product[]	products = JacksonUtils.deserializeJson("products.json", Product[].class);
	for(Product product : products)
	{
		if(product.id == id)
		{
			this.id = product.id;
			this.name = product.name;
		}
	}
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}

}
