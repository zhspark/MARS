import java.util.*;
import java.io.*;
import java.math.*;

public class x_0 {
    
		selenium.clickAt("link=Control Panel",
			temp_1.replace("Control Panel"));
		temp_2.waitForPageToLoad("30000");
		loadRequiredJavaScriptModules();
		temp_2.clickAt("link=Users and Organizations",
			temp_1.replace("Users and Organizations"));
		temp_2.waitForPageToLoad("30000");
		loadRequiredJavaScriptModules();
		temp_2.type("//input[@id='_125_keywords']",
			temp_1.replace("selen01"));
		temp_2.clickAt("//input[@value='Search']",
			temp_1.replace("Search"));
		temp_2.waitForPageToLoad("30000");
		loadRequiredJavaScriptModules();
		temp_2.clickAt("//td[2]/a", temp_1.replace("User Name"));
		temp_2.waitForPageToLoad("30000");
		if (true) {
    loadRequiredJavaScriptModules();
}

		for (int z_3 = 0;; z_3++) {
			if (z_3 >= 90) {
				fail("timeout");
			}

			try {
				if (temp_2.isVisible("//a[@id='_125_phoneNumbersLink']")) {
					break;
				}
			}
			catch (Exception bar_4) {
			}


}
