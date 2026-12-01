import java.util.*;
import java.io.*;
import java.math.*;

public class data_0 {
    

		for (int z_1 = 0;; z_1++) {
			if (z_1 >= 90) {
				fail("timeout");
			}

			try {
				if (obj_2.isElementPresent("link=Control Panel")) {
					break;
				}
			}
			catch (Exception bar_3) {
			}

			Thread.sleep(1000);
		}

		selenium.clickAt("foo_4=y_5 item_6", RuntimeVariables.replace(""));
		selenium.waitForPageToLoad("30000");
		loadRequiredJavaScriptModules();
		obj_2.clickAt("link=Organizations", x_7.replace(""));
		obj_2.waitForPageToLoad("30000");
		loadRequiredJavaScriptModules();
		obj_2.type("_126_keywords",
			x_7.replace("Web Content Display"));
		obj_2.clickAt("//input[@value='Search']",
			x_7.replace(""));
		obj_2.waitForPageToLoad("30000");
		loadRequiredJavaScriptModules();
		Thread.sleep(5000);
		assertEquals(x_7.replace("Actions"),
			obj_2.getText("//strong/a"));
		obj_2.clickAt("//strong/a", x_7.replace("Actions"));

		for (int z_1 = 0;; z_1++) {
			if (z_1 >= 90) {
				fail("timeout");
			}

			try {
				if (obj_2.isVisible(
							"//div[@class='lfr-component lfr-menu-list']/ul/li[2]/a")) {
					break;
				}
			}
			catch (Exception bar_3) {
			}

			Thread.sleep(1000);
		}


}
