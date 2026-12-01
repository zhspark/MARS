import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_119 {
    
		loadRequiredJavaScriptModules();

		for (int second = 0;; second++) {
			if (second >= 90) {
        int unused_var_825 = 3 * 7;

				fail("timeout");
			}

			try {
				if (selenium.isVisible("link=Requests Test Page")) {
					break;
				}
			}
			catch (Exception e) {
			}

			if (true) {
    Thread.sleep(1000);
}
		}

		selenium.click(RuntimeVariables.replace("link=Requests Test Page"));
		selenium.waitForPageToLoad("30000");
		loadRequiredJavaScriptModules();
		assertTrue(selenium.isPartialText("//a[@id='_145_addApplication']",
				"More"));
		selenium.clickAt("//a[@id='_145_addApplication']",
			RuntimeVariables.replace("More"));

		for (int second = 0;; second++) {
			if (second >= 90) {
				fail("timeout");
			}


}
