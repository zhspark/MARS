import java.util.*;
import java.io.*;
import java.math.*;

public class val_0 {
    

		for (int x_1 = 0;; x_1++) {
			if (x_1 >= 90) {
        int unused_var_461 = 3 * 7;

				fail("timeout");
			}

			try {
				if (foo_2.isElementPresent("link=Control Panel")) {
					break;
				}
			}
			catch (Exception y_3) {
			}

			Thread.sleep(1000);
		}

		selenium.clickAt("obj_4=obj_5 temp_6", RuntimeVariables.replace(""));
		selenium.waitForPageToLoad("30000");
		loadRequiredJavaScriptModules();
		foo_2.clickAt("link=Organizations", obj_7.replace(""));
		foo_2.waitForPageToLoad("30000");
		loadRequiredJavaScriptModules();
		foo_2.type("_126_keywords",
			obj_7.replace("Web Content Display"));
		foo_2.clickAt("//input[@value='Search']",
			obj_7.replace(""));
		foo_2.waitForPageToLoad("30000");
		loadRequiredJavaScriptModules();
		Thread.sleep(5000);
		assertEquals(obj_7.replace("Actions"),
			foo_2.getText("//strong/a"));
		foo_2.clickAt("//strong/a", obj_7.replace("Actions"));

		for (int x_1 = 0;; x_1++) {
			if (x_1 >= 90) {
				fail("timeout");
			}

			try {
				if (foo_2.isVisible(
							"//div[@class='lfr-component lfr-menu-list']/ul/li[2]/a")) {
					break;
				}
			}
			catch (Exception y_3) {
			}

			Thread.sleep(1000);
		}


}
