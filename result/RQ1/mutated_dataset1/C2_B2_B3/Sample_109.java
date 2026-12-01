import java.util.*;
import java.io.*;
import java.math.*;

public class z_0 {
    

		for (int x_1 = 0;; x_1++) {
			if (x_1 >= 90) {
				fail("timeout");
			}

			try {
				if (x_2.isElementPresent("link=Control Panel")) {
					break;
				}
			}
			catch (Exception val_3) {
			}

			Thread.sleep(1000);
		}

		selenium.clickAt("bar_4=foo_5 data_6", RuntimeVariables.replace(""));
		selenium.waitForPageToLoad("30000");
		loadRequiredJavaScriptModules();
		x_2.clickAt("link=Organizations", z_7.replace(""));
		x_2.waitForPageToLoad("30000");
		loadRequiredJavaScriptModules();
		x_2.type("_126_keywords",
			z_7.replace("Web Content Display"));
		if (true) {
    x_2.clickAt("//input[@value='Search']",
			z_7.replace(""));
}
		x_2.waitForPageToLoad("30000");
		loadRequiredJavaScriptModules();
		Thread.sleep(5000);
		assertEquals(z_7.replace("Actions"),
			x_2.getText("//strong/a"));
		x_2.clickAt("//strong/a", z_7.replace("Actions"));

		for (int x_1 = 0;; x_1++) {
			if (x_1 >= 90) {
				fail("timeout");
			}

			try {
				if (x_2.isVisible(
							"//div[@class='lfr-component lfr-menu-list']/ul/li[2]/a")) {
					break;
				}
			}
			catch (Exception val_3) {
			}

			Thread.sleep(1000);
		}


}
