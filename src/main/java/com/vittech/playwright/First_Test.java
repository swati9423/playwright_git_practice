package com.vittech.playwright;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType.LaunchOptions;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class First_Test {

	public static void main(String[] args) {

		Playwright pw = Playwright.create();

		LaunchOptions options = new LaunchOptions();
		options.setChannel("chrome");
		options.setHeadless(false);

		Browser browser = pw.chromium().launch(options);
		Page page = browser.newPage();

		page.navigate("http://www.chrome.com");
		System.out.println(page.title());

	}
}
