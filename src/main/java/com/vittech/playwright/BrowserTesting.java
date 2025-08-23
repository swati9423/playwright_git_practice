package com.vittech.playwright;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class BrowserTesting {

	public static void main(String[] args) {
		
	

		Playwright playwright = Playwright.create();
		BrowserType brType = playwright.chromium();
	//	BrowserType brType = playwright.firefox();
		//BrowserType brType = playwright.webkit();
	//	Browser browser = brType.launch(new BrowserType.LaunchOptions().setHeadless(false));
		Browser browser = brType.launch(new BrowserType.LaunchOptions().setChannel("chrome").setHeadless(false));
		Page page = browser.newPage();
		
		// navigate to the application under test
		page.navigate("http:/www.facebook.com/");
		
		String title =page.title();		
		String url =page.url();
		System.out.println(title+"  "+url);
		
		page.close();
		browser.close();
		playwright.close();
		
		
		
		
		
		
	}
}

