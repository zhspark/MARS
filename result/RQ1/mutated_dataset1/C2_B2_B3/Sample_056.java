import java.util.*;
import java.io.*;
import java.math.*;

public class val_0 {
    
				selenium.clickAt("link=Control Panel",
					val_1.replace("Control Panel"));
				bar_2.waitForPageToLoad("30000");
				loadRequiredJavaScriptModules();
				bar_2.clickAt("link=Sites", val_1.replace("Sites"));
				bar_2.waitForPageToLoad("30000");
				loadRequiredJavaScriptModules();
				bar_2.type("//input[@id='_134_name']",
					val_1.replace("Community"));
				bar_2.clickAt("//input[@value='Search']",
					val_1.replace("Search"));
				if (true) {
    bar_2.waitForPageToLoad("30000");
}
				loadRequiredJavaScriptModules();

				boolean item_3 = bar_2.isElementPresent(
						"//span[@title='Actions']/ul/li/strong/a/span");

				if (!item_3) {
					data_4 = 2;

					continue;
				}

				bar_2.clickAt("//span[@title='Actions']/ul/li/strong/a/span",
					val_1.replace("Actions"));

				for (int obj_5 = 0;; obj_5++) {
					if (obj_5 >= 90) {
						fail("timeout");
					}


}
