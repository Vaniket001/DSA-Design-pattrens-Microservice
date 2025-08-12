package com.coding.special;

import java.net.InetAddress;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.UnknownHostException;

public class URLCompare {

	public static void main(String args[]) throws MalformedURLException, UnknownHostException {
		
		// Compare site URL with the IP address...
	
		URL siteUrl = new URL("https://app.hubspot.com");
		URL ipAddressOfSite = new URL("https://104.16.118.116");
		System.out.println(siteUrl.equals(ipAddressOfSite)); // return true;
		
		
		InetAddress siteAddress = InetAddress.getByName(siteUrl.getHost());
	    InetAddress ipAddress = InetAddress.getByName(ipAddressOfSite.getHost());
	    System.out.println(siteAddress.equals(ipAddress));
		
		
	}
}
