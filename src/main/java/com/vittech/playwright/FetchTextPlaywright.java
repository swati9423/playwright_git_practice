package com.vittech.playwright;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;


public class FetchTextPlaywright {

	public static void main(String[] args) {
		Browser browser =Playwright.create().chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
		Page page =browser.newPage();
		
		page.navigate("http://www.facebook.com/");
		Locator links = page.locator("//a");
		int totalLinks =links.count();
		System.out.println(totalLinks);
		Locator h2Ele =page.locator("._8eso");
		String h2 = h2Ele.textContent();
		System.out.println(h2);
		
		String h2txt = h2Ele.innerText();
		System.out.println(h2txt);
		
		System.out.println(h2Ele.innerHTML());
		
		
		
//		links.click();
		
		// Approach-01
//		for(int i=0;i<totalLinks;i++)
//		{
//			String text =links.nth(i).textContent();
//			//String text =links.nth(i).innerText();
//			//System.out.println(text);
//			if(text.contains("Sign Up"))
//			{
//				links.nth(i).click();
//				break;
//			}
//		}
		
	//	List<String> linkText = links.allTextContents();
//		List<String> linkText = links.allInnerTexts();
//		linkText.stream().forEach(e->System.out.println(e));
		
	//	linkText.forEach(System.out::println);

		
		//		for(int i=0; i<linkText.size();i++)
//		{
//			String text =linkText.get(i);
//			System.out.println(text);
//		}
		
//		for(String txt:linkText)
//		{
//			System.out.println(txt);
//		}
	
		
		System.out.println(page.title()+"   "+page.url());
		page.close();
		browser.close();
		
	}



	}


