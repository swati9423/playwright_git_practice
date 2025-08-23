package com.vittech.playwright;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class Buildinlocators {

	public static void main(String[] args) {
		
		 Browser browser = Playwright.create().chromium().launch( new BrowserType.LaunchOptions().setHeadless(false));
		 BrowserContext context = browser.newContext();
	      Page page = context.newPage();

	      page.navigate("http://facebook.com");

	     
	      Locator heading = page.locator("h1");
	      System.out.println("Heading text: " + heading.textContent());

	      browser.close();
	    }
	  
	}

	


