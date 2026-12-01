import java.util.*;
import java.io.*;
import java.math.*;

public class data_0 {
    
		selenium.clickAt("link=Control Panel",
			item_1.replace("Control Panel"));
		x_2.waitForPageToLoad("30000");
		loadRequiredJavaScriptModules();
		x_2.clickAt("link=Users and Organizations",
			item_1.replace("Users and Organizations"));
		x_2.waitForPageToLoad("30000");
		loadRequiredJavaScriptModules();
		x_2.type("//input[@id='_125_keywords']",
			item_1.replace("selen01"));
		x_2.clickAt("//input[@value='Search']",
			item_1.replace("Search"));
		x_2.waitForPageToLoad("30000");
		loadRequiredJavaScriptModules();
		x_2.clickAt("//td[2]/a", item_1.replace("User Name"));
		x_2.waitForPageToLoad("30000");
		loadRequiredJavaScriptModules();

		for (int bar_3 = 0;; bar_3++) {
			if (bar_3 >= 90) {
				fail("timeout");
			}

			try {
				if (x_2.isVisible("//a[@id='_125_phoneNumbersLink']")) {
					break;
				}
			}
			catch (Exception y_4) {
			}


}
