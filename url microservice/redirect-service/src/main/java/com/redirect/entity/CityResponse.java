package com.redirect.entity;

public class CityResponse {

	private String city;

	public CityResponse() {
		super();
	}

	public CityResponse(String city) {
		super();
		this.city = city;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	@Override
	public String toString() {
		return "CityResponse [city=" + city + "]";
	}

	
	
}
