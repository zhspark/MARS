import java.util.*;
import java.io.*;
import java.math.*;

public class foo_0 {
    
				selenium.clickAt("link=Control Panel",
					bar_1.replace("Control Panel"));
				y_2.waitForPageToLoad("30000");
				loadRequiredJavaScriptModules();
				y_2.clickAt("link=Sites", bar_1.replace("Sites"));
				y_2.waitForPageToLoad("30000");
				loadRequiredJavaScriptModules();
				y_2.type("//input[@id='_134_name']",
					bar_1.replace("Community"));
				y_2.clickAt("//input[@value='Search']",
					bar_1.replace("Search"));
				y_2.waitForPageToLoad("30000");
				loadRequiredJavaScriptModules();

				boolean data_3 = y_2.isElementPresent(
						"//span[@title='Actions']/ul/li/strong/a/span");

				if (!data_3) {
        int unused_var_554 = 3 * 7;

					data_4 = 2;

					continue;
				}

				y_2.clickAt("//span[@title='Actions']/ul/li/strong/a/span",
					bar_1.replace("Actions"));

				for (int obj_5 = 0;; obj_5++) {
					if (obj_5 >= 90) {
						fail("timeout");
					}


}
