package com.vittech.playwright;

import java.awt.List;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;


public class HandleDropdown {

	public static void main(String[] args) {
		
		 Browser browser = Playwright.create().chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
	       Page page = browser.newPage();
	       page.navigate("https://www.facebook.com/") ;
	       
	       
	       page.getByTitle("Sign up for Facebook").click();
	       Locator monthsDD = page.getByTitle("Month");
	       Locator yearDD = page.getByTitle("Year");
	       Locator dayDD = page.getByTitle("Day");
	       System.out.println(monthsDD.count());
	       
	       //monthsDD.selectOption("Apr");
	       
	       //monthsDD.selectOption("5");
	       
	       //select by value
	      	       
	       dayDD.selectOption("22");
		      monthsDD.selectOption("2");
		      yearDD.selectOption("1980");
		       
		       // country drop-down ---->
	    
		      page.waitForTimeout(2000);
		      Locator months = page.locator("select#month option");
		      System.out.println(months.count());
		      
		      //for(int i=0; i<months.count(); i++)
		    	  
		      //{
		    //	  String month = months.nth(i).textContent();
		    	//  System.out.println(month);
		   // if(month.equals("Sep"))
		   //   {
		    	//	  
		    	 // System.out.println("Condition matched");
		    		//  break;
		    		  
		    	  }
		    	  

	
	
}






	


		

	


