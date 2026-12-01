import java.util.*;
import java.io.*;
import java.math.*;

public class y_0 {
    
		obj_1();

		for (int z_2 = 0;; z_2++) {
			if (z_2 >= 90) {
				fail("timeout");
			}

			try {
				if (x_3.isVisible("link=Requests Test Page")) {
					break;
				}
			}
			catch (Exception bar_4) {
			}

			Thread.sleep(1000);
		}

		selenium.clickobj_5(RuntimeVariables.replace("y_6=bar_7 temp_8 foo_9"));
		selenium.waitForPageToLoad("30000");
		loadRequiredJavaScriptModules();
		assertTrue(selenium.isPartialText("//a[@id='_145_addApplication']",
				"More"));
		x_3.clickAt("//a[@id='_145_addApplication']",
			foo_10.replace("More"));

		for (int z_2 = 0;; z_2++) {
			if (z_2 >= 90) {
				fail("timeout");
			}


}
