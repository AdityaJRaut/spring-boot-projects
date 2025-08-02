package com.api.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Product {

		@Id
		@GeneratedValue(strategy = GenerationType.AUTO)
	 	public int id;
	    public String title;
	    public double price;
	    public String description;
	    public String category;
	    public String image;
}
