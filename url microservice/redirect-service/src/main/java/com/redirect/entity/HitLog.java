package com.redirect.entity;

public class HitLog {

	private String shortUrl;
	private String city;

	public HitLog() {
		super();
	}

	public HitLog(String shortUrl, String city) {
		super();
		this.shortUrl = shortUrl;
		this.city = city;
	}

	public String getShortUrl() {
		return shortUrl;
	}

	public void setShortUrl(String shortUrl) {
		this.shortUrl = shortUrl;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

}
