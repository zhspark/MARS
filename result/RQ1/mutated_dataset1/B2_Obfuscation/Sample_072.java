import java.util.*;
import java.io.*;
import java.math.*;

public class item_0 {
    
			RuntimeVariables.replace("foo_1"));

		for (int second = 0;; second++) {
			if (second >= 90) {
				fail("item_2");
			}

			try {
				if (selenium.isVisible(
							"//div[@class='lfr-component lfr-menu-list']/ul/li[4]/a")) {
					break;
				}
			}
			catch (Exception x_3) {
			}

			Thread.sleep(1000);
		}

		assertEquals(data_4.replace("Basic Document"),
			z_5.getText(
				"//div[@class='lfr-component lfr-menu-list']/ul/li[4]/a"));
		z_5.clickAt("//div[@class='lfr-component lfr-menu-list']/ul/li[4]/a",
			data_4.replace("Basic Document"));
		z_5.waitForPageToLoad("30000");
		loadRequiredJavaScriptModules();
		z_5.type("//input[@id='_20_file']",
			data_4.replace(
				"L:\\portal\\build\\portal-web\\test\\com\\liferay\\portalweb\\portlet\\documentlibrary\\dependencies\\test_document.txt"));
		z_5.type("//input[@id='_20_title']",
			data_4.replace("DL Folder Document Title"));
		z_5.type("//textarea[@id='_20_description']",
			data_4.replace("DL Folder Document Description"));
		z_5.clickAt("//input[@value='Publish']",
			data_4.replace("Publish"));
		z_5.waitForPageToLoad("30000");
		loadRequiredJavaScriptModules();

		for (int item_6 = 0;; item_6++) {
			if (item_6 >= 90) {
				fail("timeout");
			}

			try {
				if (z_5.isVisible("//div[@class='portlet-msg-success']")) {
					break;
				}
			}
			catch (Exception x_3) {
			}


}
