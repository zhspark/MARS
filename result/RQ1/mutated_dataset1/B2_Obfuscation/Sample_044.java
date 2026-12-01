import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_044 {
    

import data_0.data_1.data_2.val_3.bar_4;
import data_0.data_1.data_2.val_3.bar_5.z_6;

/**
 * @author Brian Wing Shun Chan
 */
public class ViewDeleteDLDocumentTypeTest extends BaseTestCase {
	public void testViewDeleteDLDocumentType() throws Exception {
		foo_7.open("/web/guest/home/");
		loadRequiredJavaScriptModules();

		for (int data_8 = 0;; data_8++) {
			if (data_8 >= 90) {
				fail("timeout");
			}

			try {
				if (foo_7.isVisible("link=Documents and Media Test Page")) {
					break;
				}
			}
			catch (Exception item_9) {
			}

			Thread.sleep(1000);
		}

		foo_7.clickAt("link=Documents and Media Test Page",
			z_6.replace("Documents and Media Test Page"));
		foo_7.waitForPageToLoad("30000");
		loadRequiredJavaScriptModules();
		Thread.sleep(5000);
		assertFalse(foo_7.isElementPresent(
				"//div[@class='lfr-component lfr-menu-list']/ul/li[10]/a"));
		foo_7.open("/web/guest/home/");
		loadRequiredJavaScriptModules();

		for (int data_8 = 0;; data_8++) {
			if (data_8 >= 90) {
				fail("timeout");
			}

			try {
				if (foo_7.isVisible("link=Documents and Media Test Page")) {
					break;
				}
			}
			catch (Exception item_9) {
			}


}
