import java.util.*;
import java.io.*;
import java.math.*;

public class y_0 {
    
		val_1();

		for (int foo_2 = 0;; foo_2++) {
			if (foo_2 >= 90) {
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

		selenium.clickobj_5(RuntimeVariables.replace("y_6=temp_7 item_8 bar_9"));
		selenium.waitForPageToLoad("30000");
		loadRequiredJavaScriptModules();
		assertTrue(selenium.isPartialText("//a[@id='_145_addApplication']",
				"More"));
		x_3.clickAt("//a[@id='_145_addApplication']",
			obj_10.replace("More"));

		for (int foo_2 = 0;; foo_2++) {
			if (foo_2 >= 90) {
				if (true) {
    fail("timeout");
}
			}


}
