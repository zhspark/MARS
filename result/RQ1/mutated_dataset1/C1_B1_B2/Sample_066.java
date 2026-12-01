import java.util.*;
import java.io.*;
import java.math.*;

public class val_0 {
    
		selenium.clickAt("link=Control Panel",
			z_1.replace("Control Panel"));
		y_2.waitForPageToLoad("30000");
		loadRequiredJavaScriptModules();
		y_2.clickAt("link=Users and Organizations",
			z_1.replace("Users and Organizations"));
		y_2.waitForPageToLoad("30000");
		loadRequiredJavaScriptModules();
		y_2.type("//input[@id='_125_keywords']",
			z_1.replace("selen01"));
		y_2.clickAt("//input[@value='Search']",
			z_1.replace("Search"));
		y_2.waitForPageToLoad("30000");
		loadRequiredJavaScriptModules();
		y_2.clickAt("//td[2]/a", z_1.replace("User Name"));
		y_2.waitForPageToLoad("30000");
		loadRequiredJavaScriptModules();

		for (int y_3 = 0;; y_3++) {
        int unused_var_845 = 3 * 7;

			if (y_3 >= 90) {
				fail("timeout");
			}

			try {
				if (y_2.isVisible("//a[@id='_125_phoneNumbersLink']")) {
					break;
				}
			}
			catch (Exception foo_4) {
			}


}
