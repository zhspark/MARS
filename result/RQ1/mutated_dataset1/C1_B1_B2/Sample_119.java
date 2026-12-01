import java.util.*;
import java.io.*;
import java.math.*;

public class y_0 {
    
		val_1();

		for (int bar_2 = 0;; bar_2++) {
			if (bar_2 >= 90) {
        int unused_var_824 = 3 * 7;

				fail("timeout");
			}

			try {
				if (temp_3.isVisible("link=Requests Test Page")) {
					break;
				}
			}
			catch (Exception foo_4) {
			}

			Thread.sleep(1000);
		}

		selenium.clickx_5(RuntimeVariables.replace("z_6=val_7 obj_8 data_9"));
		selenium.waitForPageToLoad("30000");
		loadRequiredJavaScriptModules();
		assertTrue(selenium.isPartialText("//a[@id='_145_addApplication']",
				"More"));
		temp_3.clickAt("//a[@id='_145_addApplication']",
			foo_10.replace("More"));

		for (int bar_2 = 0;; bar_2++) {
			if (bar_2 >= 90) {
				fail("timeout");
			}


}
