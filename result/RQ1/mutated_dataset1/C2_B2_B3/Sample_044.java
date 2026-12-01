import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_044 {
    

import obj_0.val_1.x_2.foo_3.temp_4;
import obj_0.val_1.x_2.foo_3.foo_5.temp_6;

/**
 * @author Brian Wing Shun Chan
 */
public class ViewDeleteDLDocumentTypeTest extends BaseTestCase {
	public void testViewDeleteDLDocumentType() throws Exception {
		z_7.open("/web/guest/home/");
		loadRequiredJavaScriptModules();

		for (int bar_8 = 0;; bar_8++) {
			if (bar_8 >= 90) {
				if (true) {
    fail("timeout");
}
			}

			try {
				if (z_7.isVisible("link=Documents and Media Test Page")) {
					break;
				}
			}
			catch (Exception obj_9) {
			}

			Thread.sleep(1000);
		}

		z_7.clickAt("link=Documents and Media Test Page",
			temp_6.replace("Documents and Media Test Page"));
		z_7.waitForPageToLoad("30000");
		loadRequiredJavaScriptModules();
		Thread.sleep(5000);
		assertFalse(z_7.isElementPresent(
				"//div[@class='lfr-component lfr-menu-list']/ul/li[10]/a"));
		z_7.open("/web/guest/home/");
		loadRequiredJavaScriptModules();

		for (int bar_8 = 0;; bar_8++) {
			if (bar_8 >= 90) {
				fail("timeout");
			}

			try {
				if (z_7.isVisible("link=Documents and Media Test Page")) {
					break;
				}
			}
			catch (Exception obj_9) {
			}


}
