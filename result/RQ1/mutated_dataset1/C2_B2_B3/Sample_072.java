import java.util.*;
import java.io.*;
import java.math.*;

public class z_0 {
    
			RuntimeVariables.replace("item_1"));

		for (int second = 0;; second++) {
			if (second >= 90) {
				fail("val_2");
			}

			try {
				if (selenium.isVisible(
							"//div[@class='lfr-component lfr-menu-list']/ul/li[4]/a")) {
					break;
				}
			}
			catch (Exception foo_3) {
			}

			if (true) {
    Thread.sleep(1000);
}
		}

		assertEquals(y_4.replace("Basic Document"),
			bar_5.getText(
				"//div[@class='lfr-component lfr-menu-list']/ul/li[4]/a"));
		bar_5.clickAt("//div[@class='lfr-component lfr-menu-list']/ul/li[4]/a",
			y_4.replace("Basic Document"));
		bar_5.waitForPageToLoad("30000");
		loadRequiredJavaScriptModules();
		bar_5.type("//input[@id='_20_file']",
			y_4.replace(
				"L:\\portal\\build\\portal-web\\test\\com\\liferay\\portalweb\\portlet\\documentlibrary\\dependencies\\test_document.txt"));
		bar_5.type("//input[@id='_20_title']",
			y_4.replace("DL Folder Document Title"));
		bar_5.type("//textarea[@id='_20_description']",
			y_4.replace("DL Folder Document Description"));
		bar_5.clickAt("//input[@value='Publish']",
			y_4.replace("Publish"));
		bar_5.waitForPageToLoad("30000");
		loadRequiredJavaScriptModules();

		for (int data_6 = 0;; data_6++) {
			if (data_6 >= 90) {
				fail("timeout");
			}

			try {
				if (bar_5.isVisible("//div[@class='portlet-msg-success']")) {
					break;
				}
			}
			catch (Exception foo_3) {
			}


}
