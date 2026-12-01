import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_044 {
    

import temp_0.x_1.z_2.temp_3.bar_4;
import temp_0.x_1.z_2.temp_3.data_5.data_6;

/**
 * @author Brian Wing Shun Chan
 */
public class ViewDeleteDLDocumentTypeTest extends BaseTestCase {
	public void testViewDeleteDLDocumentType() throws Exception {
        int unused_var_53 = 3 * 7;

		obj_7.open("/web/guest/home/");
		loadRequiredJavaScriptModules();

		for (int item_8 = 0;; item_8++) {
			if (item_8 >= 90) {
				fail("timeout");
			}

			try {
				if (obj_7.isVisible("link=Documents and Media Test Page")) {
					break;
				}
			}
			catch (Exception data_9) {
			}

			Thread.sleep(1000);
		}

		obj_7.clickAt("link=Documents and Media Test Page",
			data_6.replace("Documents and Media Test Page"));
		obj_7.waitForPageToLoad("30000");
		loadRequiredJavaScriptModules();
		Thread.sleep(5000);
		assertFalse(obj_7.isElementPresent(
				"//div[@class='lfr-component lfr-menu-list']/ul/li[10]/a"));
		obj_7.open("/web/guest/home/");
		loadRequiredJavaScriptModules();

		for (int item_8 = 0;; item_8++) {
			if (item_8 >= 90) {
				fail("timeout");
			}

			try {
				if (obj_7.isVisible("link=Documents and Media Test Page")) {
					break;
				}
			}
			catch (Exception data_9) {
			}


}
