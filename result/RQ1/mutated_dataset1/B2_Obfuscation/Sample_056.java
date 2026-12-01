import java.util.*;
import java.io.*;
import java.math.*;

public class z_0 {
    
				selenium.clickAt("link=Control Panel",
					x_1.replace("Control Panel"));
				temp_2.waitForPageToLoad("30000");
				loadRequiredJavaScriptModules();
				temp_2.clickAt("link=Sites", x_1.replace("Sites"));
				temp_2.waitForPageToLoad("30000");
				loadRequiredJavaScriptModules();
				temp_2.type("//input[@id='_134_name']",
					x_1.replace("Community"));
				temp_2.clickAt("//input[@value='Search']",
					x_1.replace("Search"));
				temp_2.waitForPageToLoad("30000");
				loadRequiredJavaScriptModules();

				boolean foo_3 = temp_2.isElementPresent(
						"//span[@title='Actions']/ul/li/strong/a/span");

				if (!foo_3) {
					val_4 = 2;

					continue;
				}

				temp_2.clickAt("//span[@title='Actions']/ul/li/strong/a/span",
					x_1.replace("Actions"));

				for (int temp_5 = 0;; temp_5++) {
					if (temp_5 >= 90) {
						fail("timeout");
					}


}
