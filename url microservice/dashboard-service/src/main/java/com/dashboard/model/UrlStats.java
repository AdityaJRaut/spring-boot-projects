package com.dashboard.model;

public class UrlStats {

	private String shortUrl;
    private Long count;
	public UrlStats() {
		super();
	}
	public UrlStats(String shortUrl, Long count) {
		super();
		this.shortUrl = shortUrl;
		this.count = count;
	}
	public String getShortUrl() {
		return shortUrl;
	}
	public void setShortUrl(String shortUrl) {
		this.shortUrl = shortUrl;
	}
	public Long getCount() {
		return count;
	}
	public void setCount(Long count) {
		this.count = count;
	}
    
    
}
